package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import id.ac.itera.laporkampus.model.Laporan

@Composable
fun LayarDetail(
    laporan: Laporan?,
    kembali: () -> Unit
) {
    Column(Modifier.padding(16.dp)) {
        Button(onClick = kembali) {
            Text("Kembali")
        }
        Spacer(Modifier.height(16.dp))
        if (laporan != null) {
            Text(laporan.judul, style = MaterialTheme.typography.headlineMedium)
            Spacer(Modifier.height(8.dp))
            Text(laporan.lokasi, style = MaterialTheme.typography.bodyLarge)
            Spacer(Modifier.height(8.dp))
            LabelStatus(laporan.status)
        } else {
            Text("Memuat laporan...")
        }
    }
}
