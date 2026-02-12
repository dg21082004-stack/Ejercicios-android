package com.example.lib

fun main(){
    val name : String = "Juan"
    var age : Int = 28
    age = 29

    for(i in 1..10){
        println(i)
    }
    for(i in 100 downTo 0 step 10){
        println(i)
    }

    //Calculadora de propinas..
    /*
    * Crear un programa que tenga un precio de comida y un porcentaje de propina.
    * El programa debe imprimir cuanto es de propina y cuanto es el total a pagar
    * */
    //Stri9ng interpolation
    val cost = 500.0
    val percentage = 0.15
    val tip = cost * percentage
    val total = cost + tip
    println("El total es  $$total")
    println("El total es  $$tip")
}