package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.ac.itera.laporkampus.data.Sumber
import id.ac.itera.laporkampus.model.Laporan
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class DetailViewModel(id: Int, sumber: Sumber<Laporan>) : ViewModel() {
    val laporan: StateFlow<Laporan?> = sumber.pantau(id).stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), null
    )
}

@Composable
fun LayarDetail(laporan: Laporan?, kembali: () -> Unit) {
    Column(
        Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TextButton(onClick = kembali) { Text("Kembali") }
        if (laporan == null) {
            Text("Memuat...")
        } else {
            FotoLaporan(laporan)
            Text(laporan.judul, fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Text("Lokasi: ${laporan.lokasi}")
            Text("Nomor laporan: #${laporan.id}")
        }
    }
}