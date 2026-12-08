package id.ac.itera.laporkampus

import id.ac.itera.laporkampus.data.pantauStatus
import id.ac.itera.laporkampus.data.label
import id.ac.itera.laporkampus.data.pantauStatus
import kotlinx.coroutines.runBlocking
import kotlin.system.measureTimeMillis

fun main() = runBlocking {
    val aliran = pantauStatus(7)
    println("Sebelum collect")
    val waktu = measureTimeMillis {
        aliran.collect { status ->
            println("Collect 1: ${status.label()}")
        }
        aliran.collect { status ->
            println("Collect 2: ${status.label()}")
        }
    }
    println("Sesudah collect")
    println("Total: $waktu ms")
}
