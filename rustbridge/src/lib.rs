//! Veil JNI bridge — real messaging, QR, and presence control

use jni::JNIEnv;
use jni::objects::{JClass, JString};
use jni::sys::{jboolean, jstring};
use once_cell::sync::OnceCell;
use std::collections::VecDeque;
use std::sync::{Arc, Mutex};
use tokio::runtime::Runtime;
use whatsapp_rust::prelude::*;

static RUNTIME: OnceCell<Runtime> = OnceCell::new();
static QR_CODE: OnceCell<Mutex<Option<String>>> = OnceCell::new();
static CONNECTED: OnceCell<Mutex<bool>> = OnceCell::new();
static CLIENT: OnceCell<Mutex<Option<Arc<Client>>>> = OnceCell::new();
static MESSAGES: OnceCell<Mutex<VecDeque<String>>> = OnceCell::new();
static GHOST_MODE: OnceCell<Mutex<bool>> = OnceCell::new();

fn rt() -> &'static Runtime {
    RUNTIME.get_or_init(|| {
        tokio::runtime::Builder::new_multi_thread()
            .enable_all()
            .build()
            .expect("tokio runtime")
    })
}

fn qr_store() -> &'static Mutex<Option<String>> {
    QR_CODE.get_or_init(|| Mutex::new(None))
}
fn connected_store() -> &'static Mutex<bool> {
    CONNECTED.get_or_init(|| Mutex::new(false))
}
fn client_store() -> &'static Mutex<Option<Arc<Client>>> {
    CLIENT.get_or_init(|| Mutex::new(None))
}
fn msg_store() -> &'static Mutex<VecDeque<String>> {
    MESSAGES.get_or_init(|| Mutex::new(VecDeque::with_capacity(500)))
}
fn ghost_store() -> &'static Mutex<bool> {
    GHOST_MODE.get_or_init(|| Mutex::new(false))
}

fn push_msg(line: String) {
    if let Ok(mut q) = msg_store().lock() {
        if q.len() > 500 { q.pop_front(); }
        q.push_back(line);
    }
}

#[no_mangle]
pub extern "system" fn Java_com_veil_app_bridge_WhatsAppBridge_nativeStart(
    _env: JNIEnv,
    _class: JClass,
) {
    let rt = rt();
    rt.spawn(async move {
        let store = match SqliteStore::open("veil_session.db").await {
            Ok(s) => s,
            Err(_) => return,
        };

        let bot = Bot::builder()
            .with_backend(store)
            .on_qr_code(|code, _| async move {
                if let Ok(mut q) = qr_store().lock() { *q = Some(code); }
            })
            .on_connected(|client| async move {
                if let Ok(mut c) = connected_store().lock() { *c = true; }
                if let Ok(mut cl) = client_store().lock() { *cl = Some(client.clone()); }
                // Apply Ghost Mode if set
                if ghost_store().lock().map(|g| *g).unwrap_or(false) {
                    let _ = client.presence().set_unavailable().await;
                }
            })
            .on_message(|ctx| async move {
                let text = ctx.message.text_content().unwrap_or("").to_string();
                let from = format!("{}", ctx.info.source.sender);
                let chat = format!("{}", ctx.info.source.chat);
                let line = format!("{}|{}|{}", chat, from, text);
                push_msg(line);
            })
            .build()
            .await;

        if let Ok(mut bot) = bot {
            let _ = bot.run().await;
        }
    });
}

#[no_mangle]
pub extern "system" fn Java_com_veil_app_bridge_WhatsAppBridge_nativeGetQrCode(
    env: JNIEnv,
    _class: JClass,
) -> jstring {
    let qr = qr_store().lock().ok().and_then(|g| g.clone());
    match qr {
        Some(s) => env.new_string(s).map(|j| j.into_raw()).unwrap_or(std::ptr::null_mut()),
        None => std::ptr::null_mut(),
    }
}

#[no_mangle]
pub extern "system" fn Java_com_veil_app_bridge_WhatsAppBridge_nativeIsConnected(
    _env: JNIEnv,
    _class: JClass,
) -> jboolean {
    connected_store().lock().map(|g| if *g { 1 } else { 0 }).unwrap_or(0)
}

#[no_mangle]
pub extern "system" fn Java_com_veil_app_bridge_WhatsAppBridge_nativeLogout(
    _env: JNIEnv,
    _class: JClass,
) {
    if let Ok(mut c) = connected_store().lock() { *c = false; }
    if let Ok(mut q) = qr_store().lock() { *q = None; }
    if let Ok(mut cl) = client_store().lock() { *cl = None; }
}

#[no_mangle]
pub extern "system" fn Java_com_veil_app_bridge_WhatsAppBridge_nativeSendMessage(
    mut env: JNIEnv,
    _class: JClass,
    jid: JString,
    text: JString,
) -> jboolean {
    let jid_str: String = env.get_string(&jid).map(|s| s.into()).unwrap_or_default();
    let text_str: String = env.get_string(&text).map(|s| s.into()).unwrap_or_default();
    if jid_str.is_empty() || text_str.is_empty() { return 0; }

    let client = client_store().lock().ok().and_then(|g| g.clone());
    let Some(client) = client else { return 0; };

    let jid_parsed = match jid_str.parse::<Jid>() {
        Ok(j) => j,
        Err(_) => return 0,
    };

    let rt = rt();
    let result = rt.block_on(async {
        client.send_text(&jid_parsed, &text_str).await
    });

    if result.is_ok() { 1 } else { 0 }
}

#[no_mangle]
pub extern "system" fn Java_com_veil_app_bridge_WhatsAppBridge_nativePollMessages(
    env: JNIEnv,
    _class: JClass,
) -> jstring {
    let mut out = String::new();
    if let Ok(mut q) = msg_store().lock() {
        while let Some(line) = q.pop_front() {
            if !out.is_empty() { out.push('\n'); }
            out.push_str(&line);
        }
    }
    if out.is_empty() {
        std::ptr::null_mut()
    } else {
        env.new_string(out).map(|j| j.into_raw()).unwrap_or(std::ptr::null_mut())
    }
}

#[no_mangle]
pub extern "system" fn Java_com_veil_app_bridge_WhatsAppBridge_nativeSetGhostMode(
    _env: JNIEnv,
    _class: JClass,
    enabled: jboolean,
) {
    let on = enabled != 0;
    if let Ok(mut g) = ghost_store().lock() { *g = on; }
    if let Ok(cl) = client_store().lock() {
        if let Some(client) = cl.as_ref() {
            let client = client.clone();
            rt().spawn(async move {
                if on {
                    let _ = client.presence().set_unavailable().await;
                } else {
                    let _ = client.presence().set_available().await;
                }
            });
        }
    }
}
