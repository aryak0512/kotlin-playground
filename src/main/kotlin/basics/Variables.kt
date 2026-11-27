package com.aryak.basics

fun main() {

    var name: String = "Aryak" // mutable
    println(name)
    //name = name + " the Dev"
    val age: Int = 22 // immutable
    println(age)

    name = "$name the Dev"
    println(name)

}