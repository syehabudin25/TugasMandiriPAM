package id.ac.itera.laporkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.ac.itera.laporkampus.ai.SaranLaporan
import id.ac.itera.laporkampus.data.Sumber
import id.ac.itera.laporkampus.data.pesanUntuk
import id.ac.itera.laporkampus.db.DrafQueries
import id.ac.itera.laporkampus.model.Laporan
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.coroutines.cancellation.CancellationException

@OptIn(FlowPreview::class)
class FormLaporanViewModel(
    private val sumber: Sumber<Laporan>,
    private val q: DrafQueries? = null
) : ViewModel() {
    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState = _uiState.asStateFlow()

    init {
        q?.ambilDraf()?.executeAsOneOrNull()?.let { d ->
            _uiState.update {
                it.copy(judul = d.judul, lokasi = d.lokasi)
            }
        }
        if (q != null) viewModelScope.launch {
            _uiState.debounce(500).collect {
                q.simpanDraf(it.judul, it.lokasi)
            }
        }
    }

    fun ubahJudul(teks: String) =
        _uiState.update { it.copy(judul = teks.take(40)) }
    fun ubahLokasi(teks: String) =
        _uiState.update { it.copy(lokasi = teks) }
    fun ubahKategori(teks: String) =
        _uiState.update { it.copy(kategori = teks) }
    fun ubahUrgensi(teks: String) =
        _uiState.update { it.copy(urgensi = teks) }

    fun pakaiSaran(deskripsi: String, saran: SaranLaporan) =
        _uiState.update {
            it.copy(
                judul = it.judul.ifBlank { deskripsi.take(40) },
                lokasi = saran.gedung,
                kategori = saran.kategori,
                urgensi = saran.urgensi
            )
        }

    fun lampirkanFoto(foto: ByteArray?) =
        _uiState.update {
            it.copy(
                foto = foto,
                pesanFoto = if (foto == null) "Tanpa foto, laporan tetap terkirim."
                else "Foto bukti terlampir (${foto.size / 1024} KB)"
            )
        }

    fun kirim() {
        val s = _uiState.value
        if (!s.bisaKirim) return
        viewModelScope.launch {
            _uiState.value = s.copy(sedangMengirim = true)
            _uiState.value = try {
                sumber.kirim(s.keLaporan())
                q?.hapusDraf()  
                FormLaporanUiState(pesan = "Laporan terkirim")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                s.copy(pesan = pesanUntuk(e))
            }
        }
    }
}