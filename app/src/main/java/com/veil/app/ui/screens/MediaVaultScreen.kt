package com.veil.app.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun MediaVaultScreen() {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Media Vault", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(8.dp))
        Text(
            "Saved statuses, profile photos, and downloaded media stay on this device.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
        )
        Spacer(Modifier.height(16.dp))

        VaultCard("Statuses", "View and save contact statuses")
        VaultCard("Profile Photos", "Saved profile pictures")
        VaultCard("Chat Media", "Photos, videos, and documents from chats")
        VaultCard("Call Recordings", "Optional local call recordings (coming)")
    }
}

@Composable
private fun VaultCard(title: String, subtitle: String) {
    Card(modifier = Modifier.padding(vertical = 6.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
        }
    }
}
