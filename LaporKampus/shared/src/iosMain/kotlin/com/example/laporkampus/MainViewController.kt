package com.example.laporkampus

import androidx.compose.ui.window.ComposeUIViewController
import data.createDatabase

fun MainViewController() = ComposeUIViewController { App(createDatabase()) }
