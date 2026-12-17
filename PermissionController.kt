
package com.phonebot.aiassistant

import android.app.Activity
import android.content.pm.PackageManager
import android.Manifest

object PermissionController {

    fun hasMicrophonePermission(activity: Activity): Boolean {
        return activity.checkSelfPermission(
            Manifest.permission.RECORD_AUDIO
        ) == PackageManager.PERMISSION_GRANTED
    }
}
