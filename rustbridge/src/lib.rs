//! Veil JNI bridge for whatsapp-rust
//!
//! Starts a background Tokio runtime that runs the WhatsApp companion client.
//! QR codes and connection state are stored for the Android side to poll.

use jni::JNIEnv;
use jni::objects::{JClass, JString};
use jni::sys::{jboolean, jstring};
use once_cell::sync::OnceCell;
use std::sync::Mutex;
use tokio::runtime::Runtime;
use whatsapp_rust::prelude::*;

static RUNTIME: OnceCell<Runtime> = OnceCell::new();
static QR_CODE: OnceCell<Mutex<Option<String>>> = OnceCell::new();
static CONNECTED: OnceCell<Mutex<bool>> = OnceCell::new();

fn ensure_runtime() -> &'static Runtime {
    RUNTIME.get_or_init(|| {
        tokio::runtime::Builder::new_multi_thread()
            .enable_all()
            .build()
            .expect("failed to create tokio runtime")
    })
}

fn qr_store() -> &'static Mutex<Option<String>> {
    QR_CODE.get_or_init(|| Mutex::new(None))
}

fn connected_store() -> &'static Mutex<bool> {
    CONNECTED.get_or_init(|| Mutex::new(false))
}

#[no_mangle]
pub extern "system" fn Java_com_veil_app_bridge_WhatsAppBridge_nativeStart(
    _env: JNIEnv,
    _class: JClass,
) {
    let rt = ensure_runtime();
    rt.spawn(async move {
        let store = match SqliteStore::open("veil_session.db").await {
            Ok(s) => s,
            Err(_) => return,
        };

        let bot = Bot::builder()
            .with_backend(store)
            .on_qr_code(|code, _timeout| async move {
                if let Ok(mut q) = qr_store().lock() {
                    *q = Some(code);
                }
            })
            .on_connected(|_| async {
                if let Ok(mut c) = connected_store().lock() {
                    *c = true;
                }
            })
            .on_message(|ctx| async move {
                let _ = ctx;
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
    if let Ok(mut c) = connected_store().lock() {
        *c = false;
    }
    if let Ok(mut q) = qr_store().lock() {
        *q = None;
    }
}

#[no_mangle]
pub extern "system" fn Java_com_veil_app_bridge_WhatsAppBridge_nativeSendMessage(
    _env: JNIEnv,
    _class: JClass,
    _jid: JString,
    _text: JString,
) -> jboolean {
    0
}
