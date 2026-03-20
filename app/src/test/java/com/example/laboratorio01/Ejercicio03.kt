package com.example.laboratorio01

import org.junit.Test

data class Estudiante(val nombre: String, val carnet: String, val asignatura: String)

class Laboratorio01 {

    @Test
    fun main() {
        val Ciclo01 = listOf(
            Estudiante("Misco Jones", "006524", "Programación de Dispositivos Móviles"),
            Estudiante("Juancho Talarga", "00015425", "Programación de Dispositivos Móviles"),
            Estudiante("Kepo John", "0025025", "Programación de Dispositivos Móviles"),
            Estudiante("Elver Galarga", "00018024", "Análisis Numérico"),
            Estudiante("Elba Ginaso", "0025022", "Análisis Numérico"),
            Estudiante("Tomás Turbado", "00014225", "Análisis Numérico"),
            Estudiante("Phillip Ollas", "00132425", "Análisis Numérico")
        )

        val dispositivosMoviles = Ciclo01.filter { it.asignatura == "Programación de Dispositivos Móviles" }

        println("Estudiantes en Programación de Dispositivos Móviles:")
        for (estudiante in dispositivosMoviles) {
            println("-----------------------------------------------------------")
            println("Nombre: ${estudiante.nombre} | Carnet: ${estudiante.carnet}")
            println("-----------------------------------------------------------")
        }
    }
}