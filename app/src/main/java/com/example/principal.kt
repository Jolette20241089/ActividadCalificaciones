package com.example



fun main ()
{
    val califica= AnalizadorCalificaciones()
    califica.capturarCalificaciones()
    println("El promedio es: ${califica.calcularPromedio()}")
    println("Las materias aprobadas son: : ${califica.aprobadas()}")
    println("Las materias reprobadas son: ${califica.reprobadas()}")
    println("La calificacion mas alta es de: ${califica.calificaAlta()}")
    println("La calificacion mas baja es de: ${califica.calificaBaja()}")

}