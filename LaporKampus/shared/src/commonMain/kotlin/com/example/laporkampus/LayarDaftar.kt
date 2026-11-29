package com.example.laporkampus

import Model.Laporan
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.safeDrawingPadding


@Composable
fun LayarDaftar(semua : List<Laporan>){
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp).safeDrawingPadding(),
        verticalArrangement = Arrangement.spacedBy(12.dp),

    ) {
        Text("LaporKampus", fontSize = 24.sp)
        Text("${semua.size} laporan ditemukan", color = Color.Gray)
        semua.take(3).forEach {Text(it.judul)}
    }
}