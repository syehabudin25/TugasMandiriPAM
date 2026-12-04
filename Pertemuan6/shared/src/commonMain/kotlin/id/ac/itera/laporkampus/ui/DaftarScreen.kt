package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import id.ac.itera.laporkampus.ui.DaftarUiState.Berhasil
import id.ac.itera.laporkampus.ui.DaftarUiState.Gagal
import id.ac.itera.laporkampus.ui.DaftarUiState.Memuat

@Composable
fun DaftarScreen(
    vm: DaftarViewModel,
    bukaDetail: (Int) -> Unit,
    bukaForm: () -> Unit
) {
    val state by vm.uiState.collectAsState()
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        when (val s = state) {
            Memuat -> CircularProgressIndicator()
            is Berhasil ->
                LayarDaftar(s.laporan, bukaDetail, bukaForm)
            is Gagal -> PesanGagal(s.pesan, vm::muat)
        }
    }
}