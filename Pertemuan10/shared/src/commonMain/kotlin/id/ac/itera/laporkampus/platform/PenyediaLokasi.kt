package id.ac.itera.laporkampus.platform

data class Koordinat(val lat: Double, val lon: Double)

interface PenyediaLokasi {
    suspend fun sekarang(): Koordinat?   // null bila ditolak
}