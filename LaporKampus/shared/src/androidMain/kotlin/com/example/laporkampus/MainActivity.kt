package com.example.laporkampus

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import data.createDatabase
import platform.AndroidAppContext
import platform.PemberitahuAndroid

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        AndroidAppContext.context = applicationContext
        setContent {
            App(
                db = createDatabase(applicationContext),
                pemberitahu = PemberitahuAndroid(applicationContext)
            )
        }
    }
}
