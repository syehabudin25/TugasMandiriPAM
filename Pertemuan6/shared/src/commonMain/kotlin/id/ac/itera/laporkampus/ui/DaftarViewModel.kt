package id.ac.itera.laporkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.ac.itera.laporkampus.data.SumberLaporanJaringan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DaftarViewModel(
    private val sumber: SumberLaporanJaringan
) : ViewModel() {
    private val _uiState = MutableStateFlow<DaftarUiState>(DaftarUiState.Memuat)
    val uiState: StateFlow<DaftarUiState> = _uiState.asStateFlow()

    init {
        muat()
    }

    fun muat() {
        viewModelScope.launch {
            _uiState.value = DaftarUiState.Memuat
            try {
                val daftar = sumber.ambilSemua()
                _uiState.value = DaftarUiState.Berhasil(daftar)
            } catch (e: Exception) {
                _uiState.value = DaftarUiState.Gagal(e.message ?: "Gagal memuat data")
            }
        }
    }
}
