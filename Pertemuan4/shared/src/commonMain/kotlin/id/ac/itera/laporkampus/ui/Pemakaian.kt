package id.ac.itera.laporkampus.ui

import androidx.compose.runtime.Composable
import id.ac.itera.laporkampus.model.Laporan

@Composable
fun ContohPemakaian(laporan: Laporan) {
    // tiga cara memakai komponen yang sama
    KartuLaporan(laporan)
    KartuLaporan(laporan, ringkas = true)
    KartuLaporan(laporan, onKlik = { })
}