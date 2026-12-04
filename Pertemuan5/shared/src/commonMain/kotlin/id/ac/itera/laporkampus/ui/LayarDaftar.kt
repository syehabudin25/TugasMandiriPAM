package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.ac.itera.laporkampus.model.Laporan

@Composable
fun LayarDaftar(
    semua: List<Laporan>,
    bukaDetail: (Int) -> Unit = {},
    bukaForm: () -> Unit = {}
) {
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = bukaForm) {
                Icon(Icons.Default.Add, contentDescription = "Buat Laporan")
            }
        }
    ) { padding ->
        Column(Modifier.padding(padding)) {
            Text("LaporKampus", fontSize = 28.sp, modifier = Modifier.padding(16.dp))
            DaftarLaporan(semua, onPilih = { laporan -> bukaDetail(laporan.id) })
        }
    }
}
