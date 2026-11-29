package com.example.laporkampus

import Model.Laporan
import Model.StatusLaporan
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import ui.DaftarLaporan
import ui.SapaanPelapor



val contoh = listOf(
    Laporan(1, "AC Rusak", "GKU 2", null),
    Laporan(2, "Proyektor Mati", "GKU 2", null),
    Laporan(3, "Keran Bocor", "GKU 2", null),
)

val banyak = List(200) { i ->
    Laporan (i, "Laporan $i", "Lokasi $i", null, StatusLaporan.baru)

}
@Composable
@Preview
fun App() = MaterialTheme{
    DaftarLaporan(banyak, onPilih = {println("Dipilih #${it.id}")})
}