
package com.phonebot.aiassistant

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo
import android.content.Intent
import android.os.Handler
import android.os.Looper
import android.widget.Toast

class PhoneBotAccessibilityService : AccessibilityService() {

    companion object {
        var instance: PhoneBotAccessibilityService? = null
    }

    override fun onServiceConnected() {
        super.onServiceConnected()
        instance = this
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        // Screen events can be handled here.
    }

    override fun onInterrupt() {
        Toast.makeText(this, "PhoneBot Service Interrupted", Toast.LENGTH_SHORT).show()
    }

    fun goHome() {
        performGlobalAction(GLOBAL_ACTION_HOME)
    }

    fun goBack() {
        performGlobalAction(GLOBAL_ACTION_BACK)
    }

    fun stopYouTube() {
        performGlobalAction(GLOBAL_ACTION_HOME)
    }

    fun searchYouTube(query: String) {
        val nodes = rootInActiveWindow ?: return
        val searchNodes = nodes.findAccessibilityNodeInfosByText("Search")

        if (searchNodes.isNotEmpty()) {
            searchNodes.first().performAction(
                AccessibilityNodeInfo.ACTION_CLICK
            )
        }
    }

    override fun onDestroy() {
        instance = null
        super.onDestroy()
    }
}
