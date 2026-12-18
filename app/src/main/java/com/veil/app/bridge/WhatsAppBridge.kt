package com.veil.app.bridge

/**
 * JNI bridge to the Rust whatsapp-rust client.
 */
object WhatsAppBridge {
    init {
        try {
            System.loadLibrary("veil_bridge")
        } catch (e: UnsatisfiedLinkError) {
            // Library not built yet
        }
    }

    external fun nativeStart()
    external fun nativeGetQrCode(): String?
    external fun nativeSendMessage(jid: String, text: String): Boolean
    external fun nativeLogout()
    external fun nativeIsConnected(): Boolean

    fun start() = nativeStart()
    fun getQrCode(): String? = nativeGetQrCode()
    fun sendMessage(jid: String, text: String): Boolean = nativeSendMessage(jid, text)
    fun logout() = nativeLogout()
    fun isConnected(): Boolean = nativeIsConnected()
}
