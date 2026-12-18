package com.veil.app.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

data class UpdateInfo(
    val latestVersion: String,
    val releaseUrl: String,
    val isUpdateAvailable: Boolean,
    val error: String? = null,
    val message: String? = null
)

object UpdateChecker {
    private const val REPO = "harshpandita2000/veil"
    private const val CURRENT_VERSION = "1.0.0"

    suspend fun check(): UpdateInfo = withContext(Dispatchers.IO) {
        try {
            val url = URL("https://api.github.com/repos/$REPO/releases/latest")
            val conn = url.openConnection() as HttpURLConnection
            conn.requestMethod = "GET"
            conn.setRequestProperty("Accept", "application/vnd.github+json")
            conn.setRequestProperty("User-Agent", "Veil-Android")
            conn.connectTimeout = 10000
            conn.readTimeout = 10000

            when (conn.responseCode) {
                200 -> {
                    val json = conn.inputStream.bufferedReader().use { it.readText() }
                    val obj = JSONObject(json)
                    val tag = obj.optString("tag_name", "").removePrefix("v")
                    val htmlUrl = obj.optString("html_url", "https://github.com/$REPO/releases")
                    val available = tag.isNotEmpty() && compareVersions(tag, CURRENT_VERSION) > 0
                    UpdateInfo(
                        latestVersion = tag,
                        releaseUrl = htmlUrl,
                        isUpdateAvailable = available,
                        message = if (available) null else "You're up to date"
                    )
                }
                404 -> {
                    // No releases published yet
                    UpdateInfo(
                        latestVersion = CURRENT_VERSION,
                        releaseUrl = "https://github.com/$REPO/releases",
                        isUpdateAvailable = false,
                        message = "No updates published yet"
                    )
                }
                else -> UpdateInfo("", "", false, "Failed to check (${conn.responseCode})")
            }
        } catch (e: Exception) {
            UpdateInfo("", "", false, e.message ?: "Network error")
        }
    }

    private fun compareVersions(a: String, b: String): Int {
        val pa = a.split(".").map { it.toIntOrNull() ?: 0 }
        val pb = b.split(".").map { it.toIntOrNull() ?: 0 }
        val max = maxOf(pa.size, pb.size)
        for (i in 0 until max) {
            val va = pa.getOrElse(i) { 0 }
            val vb = pb.getOrElse(i) { 0 }
            if (va != vb) return va.compareTo(vb)
        }
        return 0
    }
}
