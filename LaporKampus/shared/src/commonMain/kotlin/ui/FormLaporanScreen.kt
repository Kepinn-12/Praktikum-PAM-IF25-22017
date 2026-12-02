package ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import platform.rememberAmbilFoto
import org.koin.compose.viewmodel.koinViewModel
@Composable
fun FormLaporanScreen(
    selesai: () -> Unit,
    vm: FormLaporanViewModel = koinViewModel()
) {
    val state by vm.uiState.collectAsState()
    val ambilFoto = rememberAmbilFoto { vm.lampiranFoto(it) }
    LaunchedEffect(state.pesan) {
        if (state.pesan == "Laporan terkirim") selesai()
    }
    Column(
        Modifier.padding(16.dp).safeDrawingPadding(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Laporan Baru")
        Text("Isi judul dan lokasi, lalu lampirkan foto bukti.")
        KolomTeks("Judul", state.judul, vm::ubahJudul)
        KolomTeks("Lokasi", state.lokasi, vm::ubahLokasi)
        Button(onClick = ambilFoto) { Text("Ambil foto bukti") }
        state.foto?.let { Text("Foto bukti siap dilampirkan (${it.length * 3 / 4 / 1024} KB)") }
        Button(onClick = vm::kirim, enabled = state.bisaKirim) {
            Text(if (state.sedangMengirim) "Mengirim" else "Kirim")
        }
        state.pesan?.let { Text(it) }
    }
}
