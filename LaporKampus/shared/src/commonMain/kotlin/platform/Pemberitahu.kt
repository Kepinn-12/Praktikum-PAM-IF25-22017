package platform

interface Pemberitahu {
    fun tampilkan(judul: String, isi: String)
}

object PemberitahuKosong : Pemberitahu {
    override fun tampilkan(judul: String, isi: String) = Unit
}
