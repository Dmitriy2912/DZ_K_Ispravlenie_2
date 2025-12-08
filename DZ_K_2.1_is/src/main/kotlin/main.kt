package ru.netology

fun main(){
    //за пример взял 10_000 тр
    val amount = 10_000
    //итоговая комиссия
    val commission = amount * 0.0075

    val camelCase = if (commission < 35) 35.0 else commission

    println("${camelCase} руб")
}