//! Veil Rust bridge
//!
//! Wraps whatsapp-rust and exposes a JNI interface for the Android app.
//!
//! To enable real protocol support:
//! 1. Uncomment the whatsapp-rust dependency in Cargo.toml
//! 2. Implement the functions below using the Bot / Client API
//! 3. Build with cargo-ndk for arm64-v8a
//!
//! See https://whatsapp-rust.jlucaso.com for the library docs.

use std::os::raw::c_char;

#[no_mangle]
pub extern "C" fn Java_com_veil_app_bridge_WhatsAppBridge_nativeStart() {
    // TODO: Start tokio runtime and initialize whatsapp-rust Bot
}

#[no_mangle]
pub extern "C" fn Java_com_veil_app_bridge_WhatsAppBridge_nativeGetQrCode() -> *mut c_char {
    std::ptr::null_mut()
}

#[no_mangle]
pub extern "C" fn Java_com_veil_app_bridge_WhatsAppBridge_nativeSendMessage(
    _jid: *const c_char,
    _text: *const c_char,
) -> bool {
    false
}

#[no_mangle]
pub extern "C" fn Java_com_veil_app_bridge_WhatsAppBridge_nativeLogout() {}

#[no_mangle]
pub extern "C" fn Java_com_veil_app_bridge_WhatsAppBridge_nativeIsConnected() -> bool {
    false
}
