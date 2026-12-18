package com.veil.app.data

import com.veil.app.bridge.WhatsAppBridge

enum class SessionState {
    Disconnected,
    WaitingForQr,
    Connecting,
    Connected
}

object SessionManager {
    var state: SessionState = SessionState.Disconnected
        private set

    var qrCode: String? = null
        private set

    fun startLinking() {
        state = SessionState.WaitingForQr
        WhatsAppBridge.start()
    }

    fun poll() {
        if (WhatsAppBridge.isConnected()) {
            state = SessionState.Connected
            qrCode = null
            return
        }
        val qr = WhatsAppBridge.getQrCode()
        if (!qr.isNullOrEmpty()) {
            qrCode = qr
            state = SessionState.WaitingForQr
        }
    }

    fun cancelLinking() {
        WhatsAppBridge.logout()
        state = SessionState.Disconnected
        qrCode = null
    }

    fun logout() {
        WhatsAppBridge.logout()
        state = SessionState.Disconnected
        qrCode = null
    }
}
