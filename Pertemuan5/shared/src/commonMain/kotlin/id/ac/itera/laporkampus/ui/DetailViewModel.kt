package id.ac.itera.laporkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.ac.itera.laporkampus.data.Sumber
import id.ac.itera.laporkampus.model.Laporan
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class DetailViewModel(
    id: Int,
    sumber: Sumber<Laporan>
) : ViewModel() {
    val laporan: StateFlow<Laporan?> = sumber.pantau(id)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)
}
