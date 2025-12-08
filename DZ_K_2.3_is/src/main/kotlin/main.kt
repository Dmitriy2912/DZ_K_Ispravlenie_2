package ru.netology
fun main() {
    // Примеры расчётов для разных сценариев
    println("Сумма: 800 руб., обычный → ${calculateFinalPrice(800.0, false)} руб.")
    println("Сумма: 5000 руб., обычный → ${calculateFinalPrice(5000.0, false)} руб.")
    println("Сумма: 15000 руб., обычный → ${calculateFinalPrice(15000.0, false)} руб.")
    println("Сумма: 15000 руб., постоянный → ${calculateFinalPrice(15000.0, true)} руб.")
    println("Сумма: 800 руб., постоянный → ${calculateFinalPrice(800.0, true)} руб.")
}

fun calculateFinalPrice(purchaseAmount: Double, isRegularCustomer: Boolean): Int {
    require(purchaseAmount >= 0) { "Сумма покупки не может быть отрицательной" }


    // Шаг 1. Основная скидка по сумме покупки
    val discountedPrice = when {
        purchaseAmount <= 1000.0 -> purchaseAmount  // без скидки
        purchaseAmount in 1001.0..10000.0 -> purchaseAmount - 100.0  // скидка 100 руб.
        else -> purchaseAmount * 0.95  // скидка 5%
    }

    // Шаг 2. Дополнительная скидка 1% для постоянных покупателей
    val finalPrice = if (isRegularCustomer) {
        discountedPrice * 0.99  // 1% от уже скидочной суммы
    } else {
        discountedPrice
    }

    // Округление до целых рублей (арифметическое отсечение дробной части)
    return finalPrice.toInt()
}


