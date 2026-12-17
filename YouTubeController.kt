
package com.phonebot.aiassistant

import android.content.Context
import android.content.Intent
import android.net.Uri

object YouTubeController {

    fun searchFilm(context: Context, filmName: String) {
        val url = "https://www.youtube.com/results?search_query=" +
                Uri.encode(filmName)

        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        context.startActivity(intent)
    }

    fun startFiveMinuteTimer(onFinished: () -> Unit) {
        PhoneBotTimer.startFiveMinuteTimer {
            onFinished()
        }
    }

    fun stopFilm() {
        PhoneBotAccessibilityService.instance?.stopYouTube()
    }
}
