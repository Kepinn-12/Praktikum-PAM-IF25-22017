package com.example.laporkampus

import Model.Laporan
import Model.StatusLaporan
import Profile.ProfileScreen
import ai.AsistenLaporan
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
import data.LaporanApi
import data.SumberLaporanOffline
import data.SumberLaporanJaringan
import data.buatClient
import data.pesanUntuk
import di.dataModule
import di.uiModule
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
import platform.Pemberitahu
import platform.PemberitahuKosong
import ui.DaftarLaporan
import ui.FormLaporanScreen
import ui.LayarDetail
import kotlinx.coroutines.launch


@Composable
fun App(db: LaporKampusDb, pemberitahu: Pemberitahu = PemberitahuKosong,  asisten: AsistenLaporan) = MaterialTheme {
   KoinAppAplication(application = {
       modules(dataModule, uiModule)
   }) {
       LaporKampusApp(db, pemberitahu)
   }
}

@Composable
fun LaporKampusApp(db: LaporKampusDb, pemberitahu: Pemberitahu) {
    val client = remember { buatClient() }
    val sumber = remember { SumberLaporanJaringan(LaporanApi(client)) }
    val nav = rememberNavController()
    val api = remember { LaporanApi(buatClient()) }
    val sumberLaporan = remember(api) { SumberLaporanJaringan(api) }
    val sumberOffline = remember(db, api) { SumberLaporanOffline(db, api) }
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
            startDestination = RuteForm,
            modifier = Modifier.padding(padding)
        ) {
            composable<RuteBeranda> {
                val aliranLaporan = remember(sumberOffline) { sumberOffline.pantauSemua() }
                val daftar by aliranLaporan.collectAsState(initial = emptyList())
                var pesanError by remember { mutableStateOf<String?>(null) }
                val scope = rememberCoroutineScope()
                val muatUlang: () -> Unit = {
                    scope.launch {
                        pesanError = null
                        try {
                            sumberOffline.segarkan()
                        } catch (e: Exception) {
                            pesanError = pesanUntuk(e)
                        }
                    }
                }
                LaunchedEffect(sumberOffline) { muatUlang() }
                LayarDaftar(
                    semua = daftar,
                    bukaDetail = { nav.navigate(RuteDetail(it)) },
                    bukaForm = { nav.navigate(RuteForm) },
                    pesanError = pesanError,
                    muatUlang = muatUlang
                )
            }
            composable<RuteDetail> { entry ->
                val id = entry.toRoute<RuteDetail>().id
                val vm = viewModel { DetailViewModel(id, sumber, pemberitahu) }
                val state by vm.uiState.collectAsState()
                LayarDetail(state, kembali = { nav.popBackStack() })
            }
            composable<RuteForm> {
                FormLaporanScreen(
                    selesai = {
                        nav.navigate(RuteBeranda) {
                            popUpTo(RuteForm) { inclusive = true }
                        }
                    },
                    vm = viewModel {
                        ui.FormLaporanViewModel(sumberLaporan, ui.PenyimpananDrafSqlDelight(db.drafQueries))
                    }
                )
            }
            composable<RuteAsisten> {  }
            composable<RuteProfil> { ProfileScreen() }
        }
    }
}

