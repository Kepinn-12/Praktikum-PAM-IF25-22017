package com.example.laporkampus

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import ai.AsistenGemini
import data.buatClient
import data.createDatabase
import platform.AndroidAppContext
import platform.PemberitahuAndroid

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        AndroidAppContext.context = applicationContext

        val asisten = AsistenGemini(buatClient(), BuildConfig.GEMINI_API_KEY)

        setContent {
            App(
                db = createDatabase(applicationContext),
                pemberitahu = PemberitahuAndroid(applicationContext),
                asisten = asisten
            )
        }
    }
}
