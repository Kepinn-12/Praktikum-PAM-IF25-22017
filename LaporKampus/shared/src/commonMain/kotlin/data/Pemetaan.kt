package data

import Model.Laporan
import Model.StatusLaporan
import id.ac.itera.laporkampus.db.LaporanEntity

fun LaporanEntity.keLaporan() = Laporan(
    id = id.toInt(),
    judul = judul,
    lokasi = lokasi,
    foto = null,
    status = when (status.lowercase()) {
        "diproses" -> StatusLaporan.Diproses(petugas.orEmpty())
        "selesai" -> StatusLaporan.selesai("sudah selesai")
        else -> StatusLaporan.baru
    }
)
