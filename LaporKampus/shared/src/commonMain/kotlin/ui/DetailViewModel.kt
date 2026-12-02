package nav

import Model.Laporan
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import data.PenyimpananLaporan
import data.Sumber
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import platform.Pemberitahu

sealed class DetailUiState{
    data object Memuat : DetailUiState()
    data class Ada (val laporan: Laporan) : DetailUiState()
    data object TidakDitemukan : DetailUiState()
}

class DetailViewModel(
    private val id: Int,
    sumber: Sumber<Laporan>,
    private val pemberitahu: Pemberitahu
) : ViewModel() {
    val uiState: StateFlow<DetailUiState> = sumber.pantau(id)
        .map { laporan ->
            DetailUiState.Ada(laporan)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), DetailUiState.Memuat)
}
