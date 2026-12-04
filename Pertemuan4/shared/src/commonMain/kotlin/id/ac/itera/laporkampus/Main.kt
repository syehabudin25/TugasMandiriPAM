@file:JvmName("MainCommon")

package id.ac.itera.laporkampus

import id.ac.itera.laporkampus.data.pantauStatus
import id.ac.itera.laporkampus.model.StatusLaporan
import id.ac.itera.laporkampus.model.label
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.runBlocking
import kotlin.jvm.JvmName

fun main() {
    val semua = banyak
    val baru = semua.filter { it.status is StatusLaporan.Baru }
    val judul = semua.map { it.judul }
    val terbaru = semua.sortedByDescending { it.id }
    val perLokasi = semua.groupBy { it.lokasi }
    val adaFoto = semua.count { it.fotoUrl != null }
    println(baru.size)
    println(judul)
    println(terbaru.map { it.id })
    println(adaFoto)
}