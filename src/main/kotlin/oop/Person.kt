package com.aryak.oop

import java.time.LocalDate

class Person(val name: String = "", val age: Int = 0) {

    var dob: LocalDate = LocalDate.now()

    init {
        println("Init executed")
        dob = LocalDate.now().minusYears(age.toLong())
    }

    fun action() {
        println("Walks and was born at: $dob}")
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