package Model

data class Laporan(
    val id: Int,
    val judul: String,
    val lokasi: String,
    val foto: String?,
    val status: StatusLaporan = StatusLaporan.baru
)
