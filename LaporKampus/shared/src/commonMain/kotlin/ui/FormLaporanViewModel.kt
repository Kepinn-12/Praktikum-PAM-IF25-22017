package ui

import Model.Laporan
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import data.PenyimpananLaporan
import data.Sumber
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import id.ac.itera.laporkampus.db.DrafQueries


@OptIn(FlowPreview::class)
class FormLaporanViewModel(
    private val sumber: Sumber<Laporan>,
    private val q: DrafQueries
) : ViewModel() {
    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState = _uiState.asStateFlow()

    init {
        q.ambilDraf().executeAsOneOrNull()?.let { d ->
            _uiState.update { it.copy(judul = d.judul, lokasi = d.lokasi) }
        }
        viewModelScope.launch {
            _uiState.debounce(500).collect {
                q.simpanDraf(it.judul, it.lokasi)
            }
        }
    }

    fun ubahJudul(teks: String) =
        _uiState.update { it.copy(judul = teks.take(40)) }

    fun ubahLokasi(teks: String) =
        _uiState.update { it.copy(lokasi = teks) }

    fun kirim() {
        if (!_uiState.value.bisaKirim) return
        viewModelScope.launch {
            _uiState.update { it.copy(sedangMengirim = true) }
            delay(800) // Pertemuan 6: diganti panggilan server
            _uiState.value = FormLaporanUiState(pesan = "Laporan terkirim")
            viewModelScope.launch {
                _uiState.update { it.copy(sedangMengirim = true) }
                delay(800)
                PenyimpananLaporan.tambah(_uiState.value.judul, _uiState.value.lokasi)
                _uiState.value = FormLaporanUiState(pesan = "Laporan terkirim")
            }
        }
    }
}