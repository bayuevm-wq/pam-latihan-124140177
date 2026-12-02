package id.ac.itera.hellokmp

class Greeting {
    private val platform = getPlatform()

    fun greet(): String =
        "Halo, Bayu! NIM 124140177 - berjalan di ${platform.name}"
}