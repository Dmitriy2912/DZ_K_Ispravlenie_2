package ru.netology
fun main() {
    // Примеры вызовов для разных значений likes
    printLikeMessage(0)   // "Понравилось 0 людям"
    printLikeMessage(1)   // "Понравилось 1 человеку"
    printLikeMessage(2)   // "Понравилось 2 людям"
    printLikeMessage(5)   // "Понравилось 5 людям"
    printLikeMessage(10)  // "Понравилось 10 людям"
    printLikeMessage(11)  // "Понравилось 11 людям"
    printLikeMessage(21)  // "Понравилось 21 человеку"
    printLikeMessage(32)  // "Понравилось 32 людям"
    printLikeMessage(41)  // "Понравилось 41 человеку"
}

fun printLikeMessage(likes: Int) {
    val word = when {
        // Особые случаи для чисел, оканчивающихся на 1, но не 11 (1, 21, 31, ..., 101, 121 и т. д.)
        (likes % 10 == 1) && (likes % 100 != 11) -> "человеку"
        // Остальные случаи (2–4, но не 12–14; а также 0, 5–10, 11–14 и т. п.)
        else -> "людям"
    }
    println("Понравилось $likes $word")
}