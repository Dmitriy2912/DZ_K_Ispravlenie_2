package ru.netology

fun main() {
    val itemPrice = 15_000
    val discount = 100
    val discount2 = 0.05
    val discount3 = 0.99
    // если постоянный покупатель то true, есди обычный то false
    val aregularcustomer = false //true

    val totalPrice = if (itemPrice <= 1000){
        0
    }else if (itemPrice in 1001.. 10_000){
        discount
    } else {
        (itemPrice * discount2).toInt()
    }
    val totalamount = itemPrice - totalPrice

    val finalPraice = if (aregularcustomer){
        (totalamount * discount3).toInt()
    }else
        totalamount
    println("$finalPraice rub")

}