package data

import id.ac.itera.laporkampus.data.pantauStatus
import kotlinx.coroutines.runBlocking
import id.ac.itera.laporkampus.model.label
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import id.ac.itera.laporkampus.model.StatusLaporan

fun main() = runBlocking {
    pantauStatus(7)
        .map { it.label() }
        .filter { it != StatusLaporan.Baru.label() }
        .onEach { println("Log: $it") }
        .collect { println("Notifikasi: $it") }
}


