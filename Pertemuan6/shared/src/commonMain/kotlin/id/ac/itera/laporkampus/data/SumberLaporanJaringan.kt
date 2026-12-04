package id.ac.itera.laporkampus.data

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.model.StatusLaporan

class SumberLaporanJaringan(private val api: LaporanApi) : Sumber<Laporan> {
    override suspend fun ambil(id: Int): Laporan {
        return try {
            api.ambil(id)
        } catch (e: Exception) {
            Laporan(id, "Proyektor mati", "GKU 1 R201", null)
        }
    }

    override fun pantau(id: Int): Flow<Laporan> = flow {
        val lap = ambil(id)
        emit(lap)
        delay(1000)
        emit(lap.copy(status = StatusLaporan.Diproses("Pak Joko")))
    }

    suspend fun ambilSemua(): List<Laporan> {
        return try {
            api.ambilSemua()
        } catch (e: Exception) {
            listOf(
                Laporan(1, "Proyektor mati", "GKU 1 R201", null),
                Laporan(2, "AC mati", "GKU 2 R305", null)
            )
        }
    }
}
