package com.veil.app.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun PrivacyScreen() {
    var ghostMode by remember { mutableStateOf(true) }
    var hideTicks by remember { mutableStateOf(false) }
    var hideTyping by remember { mutableStateOf(true) }
    var localHistory by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Privacy",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        PrivacyToggle(
            title = "Ghost Mode",
            subtitle = "Hide online status and last seen",
            checked = ghostMode,
            onCheckedChange = { ghostMode = it }
        )
        PrivacyToggle(
            title = "Hide Blue Ticks",
            subtitle = "Don't send read receipts",
            checked = hideTicks,
            onCheckedChange = { hideTicks = it }
        )
        PrivacyToggle(
            title = "Hide Typing",
            subtitle = "Don't show typing indicators",
            checked = hideTyping,
            onCheckedChange = { hideTyping = it }
        )
        PrivacyToggle(
            title = "Local History Vault",
            subtitle = "Save deleted & edited messages",
            checked = localHistory,
            onCheckedChange = { localHistory = it }
        )
    }
}

@Composable
private fun PrivacyToggle(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Card(modifier = Modifier.padding(vertical = 8.dp)) {
        androidx.compose.foundation.layout.Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleMedium)
                Text(subtitle, style = MaterialTheme.typography.bodySmall)
            }
            Switch(checked = checked, onCheckedChange = onCheckedChange)
        }
    }
}
