package id.ac.itera.laporkampus

import id.ac.itera.laporkampus.data.pantauStatus
import id.ac.itera.laporkampus.model.label
import kotlinx.coroutines.runBlocking
import kotlin.system.measureTimeMillis
import id.ac.itera.laporkampus.model.StatusLaporan
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map

fun main() = runBlocking {
    val mulai = System.currentTimeMillis()
    fun jam() = "[+${System.currentTimeMillis() - mulai} ms]"

    val aliran = pantauStatus(7)
    val t1 = measureTimeMillis {
        aliran.collect { println("${jam()} collect-1: ${it.label()}") }
    }
    val t2 = measureTimeMillis {
        aliran.collect { println("${jam()} collect-2: ${it.label()}") }
    }
    println("collect-1 = $t1 ms, collect-2 = $t2 ms, total = ${t1 + t2} ms")

    pantauStatus(7)
        .map { it.label() }
        .filter { it !is StatusLaporan.Baru }
        .collect { println("Notifikasi: $it") }
}