package data

import Model.Laporan
import Model.StatusLaporan
import kotlinx.serialization.Serializable

@Serializable
data class LaporanDto(
    val id: Int,
    val judul: String,
    val lokasi: String,
    val status: String,
    val petugas: String? = null,
    val catatan: String? = null,
    val foto: String? = null
)

@Serializable
data class LaporanBaruDto(
    val judul: String,
    val lokasi: String,
    val status: String,
    val petugas: String?,
    val catatan: String?,
    val foto: String? = null
)

fun LaporanDto.keLaporan() = Laporan(
    id = id,
    judul = judul,
    lokasi = lokasi,
    foto = foto,
    status = when (status.lowercase()) {
        "diproses" -> StatusLaporan.Diproses(petugas.orEmpty())
        "selesai" -> StatusLaporan.selesai(catatan ?: petugas.orEmpty())
        else -> StatusLaporan.baru

    }
)
