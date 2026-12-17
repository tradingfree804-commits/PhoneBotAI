
package com.phonebot.aiassistant

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.speech.RecognizerIntent
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.view.ViewGroup
import android.graphics.Color
import android.view.Gravity
import android.widget.Toast
import java.util.Locale

class MainActivity : Activity() {

    private lateinit var commandInput: EditText
    private lateinit var statusText: TextView

    companion object {
        private const val SPEECH_REQUEST = 100
        private const val MIC_PERMISSION = 101
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        createScreen()
    }

    private fun createScreen() {

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(28, 35, 28, 28)
            gravity = Gravity.CENTER_HORIZONTAL
            setBackgroundColor(Color.WHITE)
        }

        val title = TextView(this).apply {
            text = "PhoneBot AI Assistant"
            textSize = 25f
            setTextColor(Color.BLACK)
            gravity = Gravity.CENTER
        }

        commandInput = EditText(this).apply {
            hint = "اپنا حکم یہاں لکھیں..."
            textSize = 18f
            minLines = 2
        }

        val voiceButton = Button(this).apply {
            text = "🎤 آواز سے حکم دیں"
            setOnClickListener {
                checkMicrophonePermission()
            }
        }

        val runButton = Button(this).apply {
            text = "حکم چلائیں"
            setOnClickListener {
                val command = commandInput.text.toString().trim()

                if (command.isEmpty()) {
                    Toast.makeText(
                        this@MainActivity,
                        "پہلے اپنا حکم لکھیں یا بولیں",
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    runCommand(command)
                }
            }
        }

        statusText = TextView(this).apply {
            text = "PhoneBot تیار ہے۔ اپنا حکم دیں۔"
            textSize = 16f
            setTextColor(Color.DKGRAY)
            gravity = Gravity.CENTER
        }

        layout.addView(title)
        layout.addView(commandInput)
        layout.addView(voiceButton)
        layout.addView(runButton)
        layout.addView(statusText)

        setContentView(layout)
    }

    private fun checkMicrophonePermission() {

        if (checkSelfPermission(Manifest.permission.RECORD_AUDIO)
            != PackageManager.PERMISSION_GRANTED
        ) {
            requestPermissions(
                arrayOf(Manifest.permission.RECORD_AUDIO),
                MIC_PERMISSION
            )
        } else {
            startVoiceRecognition()
        }
    }

    private fun startVoiceRecognition() {

        try {
            val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH)

            intent.putExtra(
                RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
            )

            intent.putExtra(
                RecognizerIntent.EXTRA_LANGUAGE,
                Locale.getDefault()
            )

            intent.putExtra(
                RecognizerIntent.EXTRA_PROMPT,
                "اپنا حکم بولیں"
            )

            startActivityForResult(intent, SPEECH_REQUEST)

        } catch (e: Exception) {
            statusText.text = "آواز کی سہولت دستیاب نہیں"
        }
    }

    @Deprecated("Using activity result for speech recognition")
    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == SPEECH_REQUEST &&
            resultCode == RESULT_OK
        ) {
            val results = data?.getStringArrayListExtra(
                RecognizerIntent.EXTRA_RESULTS
            )

            val spokenText = results?.firstOrNull()

            if (!spokenText.isNullOrBlank()) {
                commandInput.setText(spokenText)
                runCommand(spokenText)
            }
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(
            requestCode,
            permissions,
            grantResults
        )

        if (requestCode == MIC_PERMISSION &&
            grantResults.firstOrNull() == PackageManager.PERMISSION_GRANTED
        ) {
            startVoiceRecognition()
        } else if (requestCode == MIC_PERMISSION) {
            statusText.text = "مائیکروفون کی اجازت درکار ہے"
        }
    }

    private fun runCommand(command: String) {

        statusText.text = "آپ کا حکم موصول ہوا: $command"

        CommandEngine.execute(this, command) { message ->
            runOnUiThread {
                statusText.text = message
            }
        }
    }
}
