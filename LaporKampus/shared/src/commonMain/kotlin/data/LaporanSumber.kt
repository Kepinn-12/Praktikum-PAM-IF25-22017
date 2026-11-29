package data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import Model.Laporan
import kotlinx.coroutines.delay
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import Model.StatusLaporan
import kotlinx.coroutines.flow.flow


fun pantauStatus (id : Int) : Flow<StatusLaporan> = flow{
    emit(StatusLaporan.baru)
    delay(1500)
    emit(StatusLaporan.Diproses("Petugas A"))
    delay(2000)
    emit(StatusLaporan.selesai("Selesai"))
}

suspend fun ambilLaporan(id: Int): Laporan {
    delay(1000)
    return Laporan(id, "AC Rusak", "GKU 2", null)
}
suspend fun ambilRiwayat(id : Int): List<String> {
    delay(800)
    return listOf("Dikirim 08.10", "Diterima 08.40", )
}
suspend fun muatDetail(id: Int): Laporan =
    withContext(Dispatchers.IO) {
        ambilLaporan(id)
    }