package com.aryak.oop

data class Employee(val id: Int = 0, val name: String = "")

fun main() {
    val e1 = Employee()
    val e2 = Employee(1, "Jim")
    println(e1)
    println(e2)
    println(e1 == e2)
}