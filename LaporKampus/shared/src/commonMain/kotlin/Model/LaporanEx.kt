package Model

fun StatusLaporan.Label(): String = when (this) {
    StatusLaporan.baru -> "Menunggu petugas"
    is StatusLaporan.Diproses -> "Ditangani ${this.petugas}"
    is StatusLaporan.selesai -> "Selesai ${this.catatan}"
}

fun Laporan.ringkas(): String = "#$id $judul, $lokasi"