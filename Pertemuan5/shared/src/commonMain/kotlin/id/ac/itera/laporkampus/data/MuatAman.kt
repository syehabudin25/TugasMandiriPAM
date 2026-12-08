package id.ac.itera.laporkampus

import kotlinx.coroutines.CancellationException
import id.ac.itera.laporkampus.data.Sumber
import id.ac.itera.laporkampus.data.SumberLaporanPalsu
import id.ac.itera.laporkampus.data.ringkas
import id.ac.itera.laporkampus.model.Laporan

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
