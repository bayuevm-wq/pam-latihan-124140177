package id.ac.itera.hellokmp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform