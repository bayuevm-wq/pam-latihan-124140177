package id.ac.itera.laporkampus

import id.ac.itera.laporkampus.data.ambilLaporan
import id.ac.itera.laporkampus.data.ambilRiwayat
import kotlinx.coroutines.async
import kotlinx.coroutines.runBlocking
import kotlin.system.measureTimeMillis

fun main() = runBlocking {
    val bersamaan = measureTimeMillis {
        val a = async { ambilLaporan(7) }
        val b = async { ambilRiwayat(7) }
        a.await(); b.await()
    }
    val berurutan = measureTimeMillis {
        ambilLaporan(7)
        ambilRiwayat(7)
    }
    val satuBaris = measureTimeMillis {
        val laporan = async { ambilLaporan(7) }.await()
        val riwayat = async { ambilRiwayat(7) }.await()
    }
    println("Bersamaan: $bersamaan ms")
    println("Berurutan: $berurutan ms")
    println("async{}.await() satu baris: $satuBaris ms")
}