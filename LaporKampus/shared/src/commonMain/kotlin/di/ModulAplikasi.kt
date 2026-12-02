package di

import Model.Laporan
import ai.AsistenLaporan
import ai.AsistenPalsu
import androidx.lifecycle.viewmodel.compose.viewModel
import data.LaporanApi
import data.SumberLaporanJaringan
import data.buatClient // sesuaikan package Laporan
import data.Sumber            // sesuaikan package interface Sumber
import nav.DetailViewModel
import ui.AsistenViewModel
import ui.FormLaporanViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import kotlin.coroutines.EmptyCoroutineContext.get

val dataModule = module {
    single { buatClient() }
    single { LaporanApi(get()) }
    single<Sumber<Laporan>> { SumberLaporanJaringan(get()) }
    single<AsistenLaporan> { AsistenPalsu() }
}
val uiModule = module {
    viewModel { FormLaporanViewModel(get()) }
    viewModel { AsistenViewModel(get()) }
    viewModel { (id: Int) -> DetailViewModel(id, get()) }
}