package com.example.laporkampus

import Model.Laporan
import Model.StatusLaporan
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import data.PenyimpananLaporan
import nav.RuteBeranda
import nav.TAB
import nav.Tab
import nav.pindahTab
import ui.DaftarLaporan
import ui.FormLaporanScreen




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
fun App() = MaterialTheme {
    var diForm by remember { mutableStateOf(false) }
    val daftar by PenyimpananLaporan.daftar.collectAsState()
    Column( Modifier.padding(16.dp).safeDrawingPadding()
    ) {
        Button(onClick = { diForm = !diForm }) {
            Text(if (diForm) "Lihat daftar" else "Lapor")
        }
        if (diForm) FormLaporanScreen(selesai = { diForm = false }) else DaftarLaporan(daftar, onPilih = { })
    }

}

@Composable
fun LaporKampusApp() {
    val nav = rememberNavController()
    Scaffold(bottomBar = {
        NavigationBar {
            val entry by nav.currentBackStackEntryAsState()
            TAB.forEach { tab ->
                NavigationBarItem(
                    selected = entry?.destination?.hasRoute(tab.rute::class) == true,
                    onClick = { pindahTab(nav, tab.rute) },
                    icon = { Icon(tab.ikon, contentDescription = null) },
                    label = { Text(tab.label) }
                )
            }
        }
    }) { padding ->
        NavHost(
            nav,
            startDestination = RuteBeranda,
            modifier = Modifier.padding(padding)
        ) { /* lima rute */ }
    }
}

