package id.ac.itera.laporkampus.data

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToOneOrNull
import id.ac.itera.laporkampus.db.LaporKampusDb
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

const val TEMA_GELAP = "tema_gelap"

class Pengaturan(private val db: LaporKampusDb) {
    val temaGelap: Flow<Boolean> =
        db.preferensiQueries.ambil(TEMA_GELAP)
            .asFlow()
            .mapToOneOrNull(Dispatchers.Default)
            .map { it?.toBoolean() ?: false }

    suspend fun ubahTema(gelap: Boolean) {
        withContext(Dispatchers.Default) {
            db.preferensiQueries.simpan(TEMA_GELAP, gelap.toString())
        }
    }
}
