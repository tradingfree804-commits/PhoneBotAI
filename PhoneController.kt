
package com.phonebot.aiassistant

import android.content.Context
import android.content.Intent
import android.net.Uri

object PhoneController {

    fun openDialer(context: Context, phoneNumber: String = "") {
        val intent = Intent(
            Intent.ACTION_DIAL,
            Uri.parse("tel:$phoneNumber")
        )

        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        context.startActivity(intent)
    }
}
