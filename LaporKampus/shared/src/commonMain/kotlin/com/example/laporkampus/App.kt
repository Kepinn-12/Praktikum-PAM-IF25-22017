package com.example.laporkampus

import Model.Laporan
import Model.StatusLaporan
import Profile.ProfileScreen
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import data.PenyimpananLaporan
import data.SumberLaporanPalsu
import id.ac.itera.laporkampus.db.LaporKampusDb
import nav.DetailViewModel
import nav.RuteAsisten
import nav.RuteBeranda
import nav.RuteDetail
import nav.RuteForm
import nav.RuteProfil
import nav.TAB
import nav.Tab
import nav.pindahTab
import ui.DaftarLaporan
import ui.FormLaporanScreen
import ui.LayarDetail


@Composable
fun App(db: LaporKampusDb) = MaterialTheme {
    LaporKampusApp(db)
}

@Composable
fun LaporKampusApp(db: LaporKampusDb) {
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
        ) {
            composable<RuteBeranda> {
                val daftar by PenyimpananLaporan.daftar.collectAsState()
                Column {
                    Button(onClick = { nav.navigate(RuteForm) }) { Text("Lapor") }
                    DaftarLaporan(daftar, onPilih = { nav.navigate(RuteDetail(it.id)) })
                }
            }
            composable<RuteDetail> { entry ->
                val id = entry.toRoute<RuteDetail>().id
                val vm = viewModel { DetailViewModel(id) }
                val state by vm.uiState.collectAsState()
                LayarDetail(state, kembali = { nav.popBackStack() })
            }
            composable<RuteForm> {
                FormLaporanScreen(
                    selesai = { nav.popBackStack() },
                    vm = viewModel {
                        ui.FormLaporanViewModel(SumberLaporanPalsu(), db.drafQueries)
                    }
                )
            }
            composable<RuteAsisten> { Text("Asisten") }
            composable<RuteProfil> { ProfileScreen() }
        }
    }
}

