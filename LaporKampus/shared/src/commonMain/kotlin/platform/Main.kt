package platform

import kotlin.math.pow


fun gedungTerdekat(posisi: Koordinat, gedung: Map<String, Koordinat>): String? =
    gedung.minByOrNull { (_, g) ->
        (g.lat - posisi.lat).pow(2) + (g.lon - posisi.lon).pow(2)
    }?.key

fun main() {
    val gedung = mapOf(
        "GKU 1" to Koordinat(1.0, 1.0),
        "GKU 2" to Koordinat(1.0, 3.0),
        "Labtek 1" to Koordinat(4.0, 1.0)
    )
    println(gedungTerdekat(Koordinat(1.2, 2.4), gedung))
}
