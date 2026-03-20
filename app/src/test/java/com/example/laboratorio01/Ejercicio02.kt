package com.example.laboratorio01

import org.junit.Test

class Calculator(
    val brand: String,
    val year: Int,
    var price: Double
) {
//FUNCIONES ARITMETICAS
    fun add(a: Double, b: Double) {
        println("$a + $b = ${a + b}")
    }

    fun substract(a: Double, b: Double) {
        println("$a - $b = ${a - b}")
    }

    fun multiply(a: Double, b: Double) {
        println("$a x $b = ${a * b}")
    }

    fun divide(a: Double, b: Double) {
        if (b == 0.0) {
            println("No se puede dividir entre cero")
        } else {
            println("$a / $b = ${a / b}")
        }
    }

//MOSTRAR DATOS
    fun printData() {
        println("MARCA: $brand")
        println("AÑO: $year")
        println("PRECIO: $price")
    }

//ACTUALIZAR PRECIO
    fun updatePrice(newPrice: Double) {
        if (newPrice > 0) {
            price = newPrice
        } else {
            println("El precio no puede ser negativo")
        }
    }
}

class CalculatorTest {
    @Test
    fun main() {
        //PRUEBAS
        val calc = Calculator("Casio", 2020, 7.50)
        println("-----------------------------------------------------------------------")
        calc.printData()
        calc.add(6.0, 7.0)
        calc.substract(3.0, 2.0)
        calc.substract(2.0, 3.0)
        calc.multiply(2.0, 3.0)
        calc.divide(2.0, 3.0)
        calc.divide(2.0, 0.0)
        calc.updatePrice(10.0)
        calc.updatePrice(-2.0)
        println("-----------------------------------------------------------------------")

    }
}