package com.aryak.basics

fun main() {

    for (i in 1..10) {
        println("Value of i is : $i")
    }

    for (j in 10 downTo 1) {
        println("Value of j is : $j")
    }

    for (j in 10 downTo 1 step 2) {
        println("Value of j is : $j")
    }

}