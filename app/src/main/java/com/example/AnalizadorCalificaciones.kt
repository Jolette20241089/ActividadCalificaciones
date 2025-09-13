package com.example

class AnalizadorCalificaciones {

     val  calificaciones= mutableListOf<Float>()

    fun capturarCalificaciones()
    {


        for (i in 1..7)
        {
            println("Ingrese la calificacion${i+0}")
            calificaciones.add(readln().toFloat())

        }
    }
    fun calcularPromedio():Float
    {
        var promedioF : Float=0f

        for(i in 1..7 )
        {
            promedioF=(promedioF + calificaciones[i-1])

        }
        promedioF=promedioF/7
        return promedioF
    }
    fun aprobadas(): Int
    {
        var aprobadas: Int=0


        for (i in 1..7)
        {
            if(calificaciones[i-1]>=7)
            {
                aprobadas=aprobadas+1
            }
        }
        return aprobadas
    }
    fun reprobadas(): Int
    {
        var reprobadas: Int=0


        for (i in 1..7)
        {
            if(calificaciones[i-1]<7)
            {
                reprobadas= reprobadas+1
            }
        }
        return reprobadas
    }
    fun calificaAlta(): Float {
        var alta = calificaciones[0]
        for (i in 1..7) {
            if (calificaciones[i-1] > alta) {
                alta = calificaciones[i-1]
            }
        }
        return alta
    }

    fun calificaBaja(): Float {
        var baja = calificaciones[0]
        for (i in 1..7) {
            if (calificaciones[i-1] < baja) {
                baja = calificaciones[i-1]
            }
        }
        return baja
    }




}


