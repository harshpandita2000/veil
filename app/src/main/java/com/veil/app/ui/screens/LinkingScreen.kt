package com.veil.app.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.veil.app.data.SessionManager
import com.veil.app.data.SessionState
import kotlinx.coroutines.delay

@Composable
fun LinkingScreen() {
    var state by remember { mutableStateOf(SessionManager.state) }
    var qr by remember { mutableStateOf(SessionManager.qrCode) }

    LaunchedEffect(state) {
        while (state == SessionState.WaitingForQr || state == SessionState.Connecting) {
            SessionManager.poll()
            state = SessionManager.state
            qr = SessionManager.qrCode
            delay(1500)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Link Account", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(16.dp))

        when (state) {
            SessionState.Disconnected -> {
                Text(
                    "No active session. Link your WhatsApp account as a companion device.\nKeep official WhatsApp installed.",
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(24.dp))
                Button(onClick = {
                    SessionManager.startLinking()
                    state = SessionManager.state
                }) {
                    Text("Start QR Linking")
                }
            }
            SessionState.WaitingForQr -> {
                Text("Scan this QR with WhatsApp → Linked devices", textAlign = TextAlign.Center)
                Spacer(Modifier.height(16.dp))
                if (qr.isNullOrEmpty()) {
                    CircularProgressIndicator()
                    Spacer(Modifier.height(8.dp))
                    Text("Generating QR…")
                } else {
                    Text(
                        qr!!,
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.bodySmall,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        "(QR string shown — image rendering coming)",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )
                }
                Spacer(Modifier.height(16.dp))
                OutlinedButton(onClick = {
                    SessionManager.cancelLinking()
                    state = SessionManager.state
                    qr = null
                }) {
                    Text("Cancel")
                }
            }
            SessionState.Connecting -> {
                CircularProgressIndicator()
                Spacer(Modifier.height(8.dp))
                Text("Connecting and syncing…")
            }
            SessionState.Connected -> {
                Text("Linked successfully!", color = MaterialTheme.colorScheme.primary)
                Text("Session is active")
                Spacer(Modifier.height(16.dp))
                OutlinedButton(onClick = {
                    SessionManager.logout()
                    state = SessionManager.state
                }) {
                    Text("Unlink")
                }
            }
        }
    }
}
