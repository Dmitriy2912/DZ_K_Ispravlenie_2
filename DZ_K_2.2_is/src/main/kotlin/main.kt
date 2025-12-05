package ru.netology

fun main() {
    val likes = 10 // можно менять для тестирования

    val suffix = if ((likes % 100 in 11..14) || (likes % 10 != 1)) {
        "to people"
    } else {
        "to a man"
    }

    println("Понравилось $likes $suffix")
}