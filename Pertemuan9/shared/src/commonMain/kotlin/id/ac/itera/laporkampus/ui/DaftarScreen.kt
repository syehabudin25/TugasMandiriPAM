package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DaftarScreen(
    vm: DaftarViewModel,
    bukaDetail: (Int) -> Unit,
    bukaForm: () -> Unit
) {
    val laporan by vm.laporan.collectAsState()
    val pesan by vm.pesan.collectAsState()
    Column(Modifier.fillMaxSize()) {
        pesan?.let {
            Box(Modifier.fillMaxWidth().padding(8.dp),
                contentAlignment = Alignment.Center) {
                PesanGagal(it, vm::segarkan)
            }
        }
        Box(Modifier.weight(1f)) {
            LayarDaftar(laporan, bukaDetail, bukaForm)
        }
    }
}
