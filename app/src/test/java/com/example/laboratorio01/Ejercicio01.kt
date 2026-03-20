package com.example.laboratorio01
import org.junit.Test
import java.time.LocalDate

class Ejercicio1 {
    class Computer(
        var ram: Int,
        var storage: Int,
        var os: String,
        val programs: Programs
    ) {
        var turnedOn: Boolean = false

        fun turnOn() {
            if (turnedOn) {
                println("La computadora está encendida")
            } else {
                println("Encendiendo...")
                turnedOn = true
            }
        }

        fun turnOff() {
            if (turnedOn) {
                println("Apagando....")
                turnedOn = false
            } else {
                println("La computadora ya está apagada")
            }
        }

        fun upgradeRam(newRam: Int) {
            ram = newRam
            println("Nueva RAM de $ram GB")
        }

        fun upgradeStorage(newStorage: Int) {
            storage = newStorage
            println("Nuevo almacenamiento de $storage GB")
        }

        fun upgradeOs(newOs: String) {
            os = newOs
            println("El nuevo OS es: $os")
        }

        fun printData() {
            println("DATOS DE TU PC")
            println("RAM: $ram GB")
            println("Almacenamiento: $storage GB")
            println("Sistema operativo: $os")
        }

        class Programs(val programs: List<String>) {
            fun showPrograms(): List<String> =
                programs.filter { it.contains(LocalDate.now().year.toString()) }
        }
    }

    @Test
    fun main() {
        val installedPrograms = Computer.Programs(
            listOf(
                "VS Code 2026",
                "Office 2021",
                "Spotify 2026",
                "Android Studio 2026",
                "FL Studio 2020"
            )
        )
        val computer = Computer(8, 1000, "Windows", installedPrograms)
        println("-----------------------------------------------------------------------")
        computer.turnOn()
        computer.printData()
        computer.upgradeRam(16)
        computer.upgradeStorage(2000)
        computer.upgradeOs("Ubuntu")
        computer.printData()
        println("Los programas de 2026 son: ${computer.programs.showPrograms()}")
        computer.turnOff()
        println("-----------------------------------------------------------------------")
    }
}