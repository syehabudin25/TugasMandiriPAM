package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material3.OutlinedButton
import id.ac.itera.laporkampus.platform.rememberAmbilFoto
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun FormLaporanScreen(
    selesai: () -> Unit = {},
    vm: FormLaporanViewModel
) {
    val state by vm.uiState.collectAsState()
    val ambilFoto = rememberAmbilFoto { vm.lampirkanFoto(it) }
    Column(Modifier.padding(16.dp)) {
        TextButton(onClick = selesai) { Text("Kembali") }
        KolomTeks("Judul", state.judul, vm::ubahJudul)
        KolomTeks("Lokasi", state.lokasi, vm::ubahLokasi)
        KolomTeks("Kategori", state.kategori, vm::ubahKategori)
        KolomTeks("Urgensi", state.urgensi, vm::ubahUrgensi)
        OutlinedButton(onClick = ambilFoto) { Text("Ambil foto bukti") }
        state.pesanFoto?.let { Text(it) }
        Button(onClick = vm::kirim, enabled = state.bisaKirim) {
            Text(if (state.sedangMengirim) "Mengirim" else "Kirim")
        }
        state.pesan?.let { Text(it) }
    }
}