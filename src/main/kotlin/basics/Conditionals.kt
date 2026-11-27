package com.aryak.basics

fun main() {
    var name = "Aryak "
    var r = if (name.length == 5) { // interesting!
        "Length is 5"
    } else {
        6
    }
    println(r)

    // switch case
    var ans = when (name.length) {
        5 -> {
            println("Length is 5")
        }

        6 -> {
            println("Length is 6")
        }

        else -> {
            println("None of these")
        }
    }

    println(ans)
}