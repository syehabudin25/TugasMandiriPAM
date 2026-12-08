package id.ac.itera.laporkampus.model

sealed class StatusLaporan {
    data object Baru : StatusLaporan()
    data class Diproses(val petugas: String) : StatusLaporan()
    data class Selesai(val catatan: String) : StatusLaporan()
    data class Ditolak(val alasan: String) : StatusLaporan()
}

fun warna(s: StatusLaporan): String = when (s) {
    is StatusLaporan.Baru -> "Merah"
    is StatusLaporan.Diproses -> "Kuning"
    is StatusLaporan.Selesai -> "Hijau"
    is StatusLaporan.Ditolak -> "Biru"
}