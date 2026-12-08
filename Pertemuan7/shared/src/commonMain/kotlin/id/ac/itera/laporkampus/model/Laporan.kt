package id.ac.itera.laporkampus.model

import id.ac.itera.laporkampus.model.StatusLaporan

data class Laporan(
    val id: Int,
    val judul: String,
    val lokasi: String,
    val fotoUrl: String?,
    val status: StatusLaporan = StatusLaporan.Baru
)

fun main() {
    val a = Laporan(7, "proyekto mati", "GKU 1 R201", null)
    val b = a.copy(judul = "proyektor mati total")
    println (a.judul)
    println (b.judul)
    println (a == Laporan(7, "proyekto mati", "GKU 1 R201", null))
}