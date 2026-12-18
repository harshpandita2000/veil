package com.veil.app.data

enum class SessionState {
    Disconnected,
    WaitingForQr,
    Connecting,
    Connected
}

object SessionManager {
    var state: SessionState = SessionState.Disconnected
        private set

    fun startLinking() {
        state = SessionState.WaitingForQr
        // TODO: Call Rust bridge to generate QR
    }

    fun cancelLinking() {
        state = SessionState.Disconnected
    }

    fun onLinked() {
        state = SessionState.Connected
    }

    fun logout() {
        state = SessionState.Disconnected
    }
}
