package id.ac.itera.laporkampus

import androidx.compose.material3.*
import androidx.compose.runtime.*
import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.ui.DaftarLaporan

val banyak = List(200) { i ->
    Laporan(i, "Laporan ke-$i", "GKU ${i % 3 + 1}", null)
}

@Composable
fun App() = MaterialTheme {
    DaftarLaporan(banyak, onPilih = { println("Dipilih #${it.id}") })
}