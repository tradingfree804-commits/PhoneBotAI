
package com.phonebot.aiassistant

import android.content.Context
import android.content.Intent
import android.net.Uri

object CommandEngine {

    fun execute(
        context: Context,
        command: String,
        callback: (String) -> Unit
    ) {
        val task = command.lowercase().trim()

        when {
            containsAny(task, "whatsapp", "واٹس ایپ", "واتس اپ") -> {
                openApp(context, "com.whatsapp", callback)
            }

            containsAny(task, "youtube", "یوٹیوب", "यूट्यूब") -> {
                openYouTube(context, callback)
            }

            containsAny(task, "chrome", "کروم", "क्रोम") -> {
                openApp(context, "com.android.chrome", callback)
            }

            containsAny(task, "settings", "setting", "سیٹنگز", "सेटिंग") -> {
                openSettings(context, callback)
            }

            containsAny(task, "home", "ghar", "گھر", "ہوم") -> {
                callback("گھر جانے کے لیے اگلے مرحلے میں Accessibility شامل ہوگی۔")
            }

            else -> {
                callback("یہ حکم ابھی دستیاب نہیں۔ دوبارہ کوشش کریں۔")
            }
        }
    }

    private fun containsAny(
        text: String,
        vararg words: String
    ): Boolean {
        return words.any { text.contains(it) }
    }

    private fun openApp(
        context: Context,
        packageName: String,
        callback: (String) -> Unit
    ) {
        try {
            val intent = context.packageManager
                .getLaunchIntentForPackage(packageName)

            if (intent != null) {
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                context.startActivity(intent)
                callback("ایپ کھولی جا رہی ہے۔")
            } else {
                callback("یہ ایپ آپ کے موبائل میں انسٹال نہیں ہے۔")
            }

        } catch (e: Exception) {
            callback("ایپ کھولنے میں مسئلہ: ${e.message}")
        }
    }

    private fun openYouTube(
        context: Context,
        callback: (String) -> Unit
    ) {
        try {
            val intent = context.packageManager
                .getLaunchIntentForPackage("com.google.android.youtube")

            if (intent != null) {
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                context.startActivity(intent)
                callback("YouTube کھولا جا رہا ہے۔")
            } else {
                val webIntent = Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("https://www.youtube.com")
                )
                webIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                context.startActivity(webIntent)
                callback("YouTube ویب سائٹ کھولی جا رہی ہے۔")
            }

        } catch (e: Exception) {
            callback("YouTube کھولنے میں مسئلہ: ${e.message}")
        }
    }

    private fun openSettings(
        context: Context,
        callback: (String) -> Unit
    ) {
        try {
            val intent = Intent(
                android.provider.Settings.ACTION_SETTINGS
            )
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(intent)
            callback("موبائل کی Settings کھولی جا رہی ہیں۔")

        } catch (e: Exception) {
            callback("Settings کھولنے میں مسئلہ۔")
        }
    }
}
