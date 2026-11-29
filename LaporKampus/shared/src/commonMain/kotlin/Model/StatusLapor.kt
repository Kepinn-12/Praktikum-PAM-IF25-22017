package Model

sealed class StatusLaporan {
    data object baru : StatusLaporan()
    data class Diproses (val petugas : String) : StatusLaporan()
    data class selesai (val catatan: String) : StatusLaporan()
}