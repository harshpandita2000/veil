//! Veil Rust bridge
//!
//! Wraps whatsapp-rust and exposes JNI for Android.

use std::os::raw::c_char;

#[no_mangle]
pub extern "C" fn Java_com_veil_app_bridge_WhatsAppBridge_nativeStart() {
    // TODO: Initialize whatsapp-rust Bot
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
