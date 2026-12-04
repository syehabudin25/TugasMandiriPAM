package id.ac.itera.laporkampus.data

import io.ktor.client.HttpClient
import id.ac.itera.laporkampus.model.Laporan

class LaporanApi(private val client: HttpClient) {
    suspend fun ambilSemua(): List<Laporan> {
        return listOf(
            Laporan(1, "Proyektor mati", "GKU 1 R201", null),
            Laporan(2, "AC mati", "GKU 2 R305", null),
            Laporan(3, "Keran bocor", "Perpustakaan", null)
        )
    }

    suspend fun ambil(id: Int): Laporan {
        return Laporan(id, "Laporan #$id", "Lokasi $id", null)
    }
}
