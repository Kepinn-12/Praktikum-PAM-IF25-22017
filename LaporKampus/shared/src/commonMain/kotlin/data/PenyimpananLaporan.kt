package data

import Model.Laporan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

object PenyimpananLaporan {
    private val dataAwal = listOf(
        Laporan(1, "Lampu jalan mati", "Gerbang Utama"),
        Laporan(2, "Jalan berlubang", "Dekat Gedung C"),
        Laporan(3, "Keran air bocor", "Masjid At-Tanwir"),
        Laporan(4, "AC tidak dingin", "Gedung Kuliah Umum 1"),
        Laporan(5, "Proyektor buram", "Lab IoT"),
        Laporan(6, "Parkiran penuh", "Area Gedung E"),
        Laporan(7, "WiFi putus-putus", "Perpustakaan GKU 2 ITERA")
    )
    private val _daftar = MutableStateFlow(dataAwal) // tiga laporan dari pertemuan 3
    val daftar: StateFlow<List<Laporan>> = _daftar.asStateFlow()

    fun tambah(judul: String, lokasi: String) = _daftar.update { lama ->
        lama + Laporan(lama.size + 1, judul, lokasi)
    }
}