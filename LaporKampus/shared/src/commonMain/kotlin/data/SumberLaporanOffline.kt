package data

import Model.Laporan
import id.ac.itera.laporkampus.db.LaporKampusDb
import kotlinx.coroutines.flow.Flow
import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.map

class SumberLaporanOffline(
    private val db: LaporKampusDb,
    private val api: LaporanApi
) {
    fun pantauSemua(): Flow<List<Laporan>> =
        db.laporanQueries.semua()
            .asFlow()
            .mapToList(Dispatchers.IO)
            .map { daftar ->
                daftar.map { row ->
                    Laporan(
                        id = row.id.toInt(),
                        judul = row.judul,
                        lokasi = row.lokasi,
                        foto = null
                    )
                }
            }

    suspend fun segarkan() {
        val dariServer = api.semua() // bisa gagal
        db.transaction {
            db.laporanQueries.hapusSemua()
            dariServer.forEach {
                db.laporanQueries.simpan(
                    it.id.toLong(), it.judul, it.lokasi, it.status, it.petugas
                )
            }
        }
    }
}