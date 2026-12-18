package com.veil.app.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.veil.app.bridge.WhatsAppBridge

@Composable
fun PrivacyScreen() {
    var ghostMode by remember { mutableStateOf(false) }
    var hideTicks by remember { mutableStateOf(false) }
    var hideTyping by remember { mutableStateOf(false) }
    var keepDeleted by remember { mutableStateOf(true) }
    var appLock by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text("Privacy", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(8.dp))
        Text(
            "Controls apply on this device. Official WhatsApp stays your main app.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
        )
        Spacer(Modifier.height(16.dp))

        PrivacyRow("Ghost Mode", "Appear offline. Hide last seen while using Veil.", ghostMode) {
            ghostMode = it
            WhatsAppBridge.setGhostMode(it)
        }
        PrivacyRow("Hide Read Ticks", "Don’t send blue ticks or voice played receipts.", hideTicks) { hideTicks = it }
        PrivacyRow("Hide Typing", "Don’t show typing or recording status.", hideTyping) { hideTyping = it }
        PrivacyRow("Keep Deleted Messages", "Save deleted and edited messages locally.", keepDeleted) { keepDeleted = it }
        PrivacyRow("App Lock", "Require biometric or PIN to open Veil.", appLock) { appLock = it }

        Spacer(Modifier.height(24.dp))
        Text("Per-chat overrides", style = MaterialTheme.typography.titleMedium)
        Text(
            "Open any chat → menu → Privacy to set different rules for that conversation.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
        )
    }
}

@Composable
private fun PrivacyRow(title: String, subtitle: String, checked: Boolean, onChange: (Boolean) -> Unit) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp)) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleMedium)
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
            }
            Switch(checked = checked, onCheckedChange = onChange)
        }
    }
}
