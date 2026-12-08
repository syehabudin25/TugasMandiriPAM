package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.ac.itera.laporkampus.ai.SaranLaporan

@Composable
fun LayarAsisten(
    vm: AsistenViewModel,
    pakai: (deskripsi: String, saran: SaranLaporan) -> Unit
) {
    val ui by vm.ui.collectAsState()
    var deskripsi by remember { mutableStateOf("") }
    Column(
        Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Asisten laporan", fontSize = 24.sp)
        OutlinedTextField(
            value = deskripsi,
            onValueChange = { deskripsi = it },
            label = { Text("Deskripsi kerusakan") },
            modifier = Modifier.fillMaxWidth()
        )
        Text("Jangan tulis NIM, nomor HP, atau nama orang. Teks ini diproses layanan AI.",
            fontSize = 12.sp)
        Button(
            onClick = { vm.minta(deskripsi) },
            enabled = deskripsi.isNotBlank() && ui !is AsistenUiState.Memuat
        ) { Text("Minta saran") }

        when (val s = ui) {
            AsistenUiState.Kosong -> {}
            AsistenUiState.Memuat -> CircularProgressIndicator()
            is AsistenUiState.Gagal -> Text(s.pesan)
            is AsistenUiState.Saran -> KartuSaran(
                saran = s.isi,
                abaikan = vm::abaikan,
                pakai = { pakai(deskripsi, it) }
            )
        }
    }
}

@Composable
fun KartuSaran(
    saran: SaranLaporan,
    abaikan: () -> Unit,
    pakai: (SaranLaporan) -> Unit
) {
    var kategori by remember(saran) { mutableStateOf(saran.kategori) }
    var gedung by remember(saran) { mutableStateOf(saran.gedung) }
    var urgensi by remember(saran) { mutableStateOf(saran.urgensi) }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            AssistChip(onClick = {}, label = { Text("Saran AI") })
            OutlinedTextField(kategori, { kategori = it }, label = { Text("Kategori") })
            OutlinedTextField(gedung, { gedung = it }, label = { Text("Gedung") })
            OutlinedTextField(urgensi, { urgensi = it }, label = { Text("Urgensi") })
            if (saran.alasan.isNotBlank()) Text(saran.alasan, fontSize = 12.sp)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = abaikan) { Text("Abaikan") }
                Button(onClick = {
                    pakai(saran.copy(kategori = kategori, gedung = gedung, urgensi = urgensi))
                }) { Text("Pakai") }
            }
        }
    }
}