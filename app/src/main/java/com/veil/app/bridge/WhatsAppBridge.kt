package com.veil.app.bridge

object WhatsAppBridge {
    init {
        try {
            System.loadLibrary("veil_bridge")
        } catch (e: UnsatisfiedLinkError) {
            // Native lib not loaded yet
        }
    }

    external fun nativeStart()
    external fun nativeGetQrCode(): String?
    external fun nativeSendMessage(jid: String, text: String): Boolean
    external fun nativeLogout()
    external fun nativeIsConnected(): Boolean
    external fun nativePollMessages(): String?
    external fun nativeSetGhostMode(enabled: Boolean)

    fun start() = nativeStart()
    fun getQrCode(): String? = nativeGetQrCode()
    fun sendMessage(jid: String, text: String): Boolean = nativeSendMessage(jid, text)
    fun logout() = nativeLogout()
    fun isConnected(): Boolean = nativeIsConnected()
    fun pollMessages(): String? = nativePollMessages()
    fun setGhostMode(enabled: Boolean) = nativeSetGhostMode(enabled)
}
