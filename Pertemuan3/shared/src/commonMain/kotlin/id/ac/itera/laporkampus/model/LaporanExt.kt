package id.ac.itera.laporkampus.model

fun StatusLaporan.label(): String = when (this) {
    StatusLaporan.Baru -> "Menunggu petugas"
    is StatusLaporan.Diproses -> "Ditangani $petugas"
    is StatusLaporan.Selesai -> "Selesai: $catatan"
    is StatusLaporan.Ditolak -> "Ditolak"
}
fun Laporan.ringkas(): String = "#$id $judul, $lokasi"

fun mainLaporanExtDemo() {
    val a = Laporan(7, "Proyektor mati", "GKU 1 R201", null)
    val b = a.copy(id = 8, status = StatusLaporan.Diproses("Pak Joko"))
    val belum = listOf(a, b).filter { it.status is StatusLaporan.Baru }
    println(belum.map { it.ringkas() })
    println(b.status.label())
}