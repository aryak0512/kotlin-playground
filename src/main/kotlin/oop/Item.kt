package com.aryak.oop

class Item(val itemId: String = "", var price: Double = 0.0) {

    var description: String = ""

    // secondary constructor
    constructor(_description: String) : this() {
        description = _description
    }

    fun printInfo() {
        println("Item Id: ${itemId} Price: ${price} and description : ${description}")
    }
}

fun main() {
    val item1 = Item(_description = "good item")
    item1.printInfo()
    item1.price = 90.0
    item1.printInfo()

}