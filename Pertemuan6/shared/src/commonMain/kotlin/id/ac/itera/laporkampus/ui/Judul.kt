package id.ac.itera.laporkampus.ui

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import id.ac.itera.laporkampus.model.Laporan

@Composable
fun Judul(laporan: Laporan) {
    Text(text = laporan.judul)
}
