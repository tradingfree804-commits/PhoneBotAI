
package com.phonebot.aiassistant

object OfflineCommandEngine {

    fun understand(command: String): String {
        val text = command.lowercase().trim()

        return when {
            listOf("whatsapp", "واٹس ایپ", "واتس اپ")
                .any { text.contains(it) } -> "whatsapp"

            listOf("youtube", "یوٹیوب", "यूट्यूब")
                .any { text.contains(it) } -> "youtube"

            listOf("chrome", "کروم")
                .any { text.contains(it) } -> "chrome"

            listOf("settings", "سیٹنگز", "सेटिंग")
                .any { text.contains(it) } -> "settings"

            listOf("home", "ghar", "گھر", "ہوم")
                .any { text.contains(it) } -> "home"

            listOf("back", "واپس", "پیچھے")
                .any { text.contains(it) } -> "back"

            else -> "unknown"
        }
    }
}
