package data

import kotlinx.coroutines.runBlocking
import model.label
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import model.StatusLaporan

fun main() = runBlocking {
    pantauStatus(7)
        .map { it.label() }
        .filter { it != StatusLaporan.Baru.label() }
        .onEach { println("Log: $it") }
        .collect { println("Notifikasi: $it") }
}


