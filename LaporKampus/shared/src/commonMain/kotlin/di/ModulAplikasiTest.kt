package di

import Model.Laporan
import ai.AsistenGagal
import ai.AsistenLaporan
import data.Sumber
import Model.Laporan
import org.koin.core.component.get
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import org.koin.dsl.module
import org.koin.test.KoinTest
import ui.FormLaporanViewModel
import kotlin.coroutines.EmptyCoroutineContext.get
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertFalse
val modulUji = module {
    single<Sumber<Laporan>> { SumberUji() }
    single<AsistenLaporan> { AsistenGagal() }
}
class ModulAplikasiTest : KoinTest {
    @BeforeTest fun mulai() {
        startKoin { modules(uiModule, modulUji) }
    }
    @AfterTest fun selesai() = stopKoin()
    @Test
    fun formViewModelDirakitKoin() {
        val vm = get<FormLaporanViewModel>()
        assertFalse(vm.uiState.value.bisaKirim)
    }
}