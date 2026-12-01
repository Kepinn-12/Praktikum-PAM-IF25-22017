package data

import kotlinx.coroutines.flow.Flow
import Model.Laporan
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.flow

interface Sumber <T>{
    suspend fun semua(): List<T>
    suspend fun ambil(id : Int) : T
    fun pantau(id : Int) : Flow<T>
    suspend fun kirim(baru : T) : T
}

fun contohLaporan(id : Int) = Laporan(id, "AC Rusak", "GKU 2", null)

class SumberLaporanPalsu : Sumber<Laporan>{
    override suspend fun ambil(id: Int): Laporan {
        delay(1000)
        return contohLaporan(id)
    }
    override fun pantau(id: Int): Flow<Laporan> = flow{
        emit(contohLaporan(id))
    }
    override suspend fun semua(): List<Laporan> {
        delay(1000)
        return listOf(contohLaporan(1))
    }

    override suspend fun kirim(baru: Laporan): Laporan {
        delay(1000)
        return baru
    }
}