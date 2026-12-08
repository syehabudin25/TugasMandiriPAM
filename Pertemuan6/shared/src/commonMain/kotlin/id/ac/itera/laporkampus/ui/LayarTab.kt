package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun LayarAsisten() {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text("Asisten AI, diisi di minggu 9")
    }
}

@Composable
fun LayarProfil() {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text("Profil dan pengaturan")
    }
}