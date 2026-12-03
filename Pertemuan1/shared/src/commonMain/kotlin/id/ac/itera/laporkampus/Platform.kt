package id.ac.itera.laporkampus

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform

expect fun namaPlatform(): String

fun sapaan(): String =
    "Halo, Syehabudin!\nNIM: 124140102\nBerjalan di ${namaPlatform()}"
