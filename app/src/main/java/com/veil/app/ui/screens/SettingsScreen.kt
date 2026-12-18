package com.veil.app.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.veil.app.data.UpdateChecker
import com.veil.app.data.UpdateInfo
import kotlinx.coroutines.launch

@Composable
fun SettingsScreen(onNavigate: (String) -> Unit = {}) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var updateInfo by remember { mutableStateOf<UpdateInfo?>(null) }
    var checking by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Settings", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(16.dp))

        SettingItem("Privacy", "Ghost Mode, ticks, typing, locks") { onNavigate("privacy") }
        SettingItem("Media Vault", "Statuses, photos, downloaded media") { onNavigate("media") }
        SettingItem("Link Account", "QR or phone number linking") { onNavigate("link") }
        SettingItem("Appearance", "Theme, bubbles, fonts (coming)") {}
        SettingItem("Notifications", "Message and call alerts") {}

        Spacer(Modifier.height(16.dp))
        Text("Updates", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(8.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Current version: 1.0.0", style = MaterialTheme.typography.bodyMedium)

                if (checking) {
                    Spacer(Modifier.height(8.dp))
                    CircularProgressIndicator()
                } else if (updateInfo == null) {
                    Spacer(Modifier.height(8.dp))
                    Button(onClick = {
                        checking = true
                        scope.launch {
                            updateInfo = UpdateChecker.check()
                            checking = false
                        }
                    }) {
                        Text("Check for updates")
                    }
                } else if (updateInfo!!.error != null) {
                    Spacer(Modifier.height(8.dp))
                    Text(updateInfo!!.error!!, color = MaterialTheme.colorScheme.error)
                    Spacer(Modifier.height(8.dp))
                    Button(onClick = { updateInfo = null }) { Text("Retry") }
                } else if (updateInfo!!.isUpdateAvailable) {
                    Spacer(Modifier.height(8.dp))
                    Text("New version available: ${updateInfo!!.latestVersion}")
                    Spacer(Modifier.height(8.dp))
                    Button(onClick = {
                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(updateInfo!!.releaseUrl))
                        context.startActivity(intent)
                    }) {
                        Text("Download update")
                    }
                } else {
                    Spacer(Modifier.height(8.dp))
                    Text(updateInfo!!.message ?: "You're up to date")
                }
            }
        }

        Spacer(Modifier.height(16.dp))
        SettingItem("About", "Veil · independent open-source companion") {}
    }
}

@Composable
private fun SettingItem(title: String, subtitle: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clickable(onClick = onClick)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
        }
    }
}
