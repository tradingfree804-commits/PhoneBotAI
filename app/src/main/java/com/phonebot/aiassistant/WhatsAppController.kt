
package com.phonebot.aiassistant

import android.content.Context
import android.content.Intent
import android.net.Uri

object WhatsAppController {

    fun openWhatsApp(context: Context) {
        val intent = context.packageManager
            .getLaunchIntentForPackage("com.whatsapp")

        if (intent != null) {
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(intent)
        }
    }

    fun openChat(context: Context, phoneNumber: String) {
        val cleanNumber = phoneNumber.replace(Regex("[^0-9+]"), "")
        val url = "https://wa.me/" + cleanNumber.replace("+", "")

        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        context.startActivity(intent)
    }
}
