
package com.phonebot.aiassistant

import android.os.Handler
import android.os.Looper

object PhoneBotTimer {

    private val handler = Handler(Looper.getMainLooper())

    fun startFiveMinuteTimer(onFinished: () -> Unit) {
        handler.removeCallbacksAndMessages(null)

        handler.postDelayed({
            onFinished()
        }, 5 * 60 * 1000L)
    }

    fun cancelTimer() {
        handler.removeCallbacksAndMessages(null)
    }
}
