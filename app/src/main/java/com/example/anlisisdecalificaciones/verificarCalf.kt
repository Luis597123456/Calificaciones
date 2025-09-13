package com.example.anlisisdecalificaciones
class verificarCalf {
    var calificaciones = mutableListOf<Float>()
    fun AggCalificacion(calificacion:Float){
        calificaciones.add(calificacion)
    }
    //función para capturar calificaciones
    fun capturaDeCalf() {
        for (i in 1..7) {
            var entrada: String?//este tipo de dato puede aceptar texto y null//
            var calificacion: Float
            do {
                println("Captura la calificación : $i")
                entrada = readLine()
            } while (entrada.isNullOrBlank())
            calificacion = entrada.toFloat()
            AggCalificacion(calificacion)
        }
    }
    ///función para imprimir calificaciones
    fun imprimirCalf()
    {
        println("Las calificaciones son: ")
        for (i in 1 .. calificaciones.size){
            println("La calificacion ${i} es: ${calificaciones[i-1]}")
        }
    }
    ///función con contador para determinar la cantidad de reprobados
    fun reprobados()
    {
        var rep: Int=0
        for (i in calificaciones)
        {
            if (i<7.0f) {
                rep++
            }
        }
        println(rep)
    }
    //función para determinar la cantidad de aprobados
    fun aprobados()
    {
        var apr : Int=0
        for (i in calificaciones)
            if (i>=7.0f)
            {
                apr++
            }
        println(apr)
    }
    ////función para calcular el promedio total de las calificaciones
    fun calcularProm()
    {
        var cal = calificaciones.average()
        var calf = String.format("%.2f",cal)
        println("El promedio total de las calificaciones es: ${calf}")
    }
    ///función para obtener la calificacion máxima
    fun obtCalficacionMax()
    {
        var max = calificaciones.maxOrNull()
        println("La calificación máxima es: ${max}")
    }
    ///funcion para obtener la calificación mínima
    fun obtCalificacionMin()
    {
        var min = calificaciones.minOrNull()
        println("La calificacion mínima es: ${min}")
    }
}