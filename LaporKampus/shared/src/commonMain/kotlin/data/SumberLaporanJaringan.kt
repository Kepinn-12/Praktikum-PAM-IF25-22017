package data

import Model.Laporan
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class SumberLaporanJaringan(private val api: LaporanApi) : Sumber<Laporan> {
    override suspend fun semua() = api.semua().map { it.keLaporan() }
    override suspend fun ambil(id: Int) = api.ambil(id).keLaporan()
    override fun pantau(id: Int): Flow<Laporan> = flow { emit(ambil(id)) }
    override suspend fun kirim(baru: Laporan) =
        api.kirim(
            LaporanBaruDto(
                judul = baru.judul,
                lokasi = baru.lokasi,
                status = "Baru",
                petugas = null,
                catatan = null,
                foto = baru.foto
            )
        ).keLaporan()
}
