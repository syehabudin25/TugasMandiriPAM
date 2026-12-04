package data

import kotlinx.coroutines.CancellationException
import model.Laporan
import model.ringkas
val sumber: Sumber<Laporan> = SumberLaporanPalsu()
suspend fun muatAman(id: Int): String =
    try {
        require(id > 0) { "id harus positif" }
        sumber.ambil(id).ringkas()
    } catch (e: CancellationException) {
        throw e // pembatalan jangan ditelan
    } catch (e: Exception) {
        "Gagal memuat laporan #$id"
    }
