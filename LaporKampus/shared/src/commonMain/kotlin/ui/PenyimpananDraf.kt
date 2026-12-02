package ui

import id.ac.itera.laporkampus.db.DrafQueries

data class DrafForm(val judul: String, val lokasi: String)

interface PenyimpananDraf {
    fun ambilDraf(): DrafForm?
    fun simpanDraf(judul: String, lokasi: String)
    fun hapusDraf()
}

class PenyimpananDrafSqlDelight(
    private val queries: DrafQueries
) : PenyimpananDraf {
    override fun ambilDraf(): DrafForm? = queries.ambilDraf().executeAsOneOrNull()?.let {
        DrafForm(it.judul, it.lokasi)
    }

    override fun simpanDraf(judul: String, lokasi: String) {
        queries.simpanDraf(judul, lokasi)
    }

    override fun hapusDraf() {
        queries.hapusDraf()
    }
}
