package com.aryak.oop

class Person(val name: String = "", val age: Int = 0) {

    fun action() {
        println("Walks")
    }
}


fun main() {
    val person1 = Person("Aryak", 10)
    println(person1)
    person1.action()

    val person2 = Person()
    println(person2)
    person2.action()
}