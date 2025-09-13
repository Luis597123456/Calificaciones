package com.example.anlisisdecalificaciones

fun main()
{
    val cal =  verificarCalf()
    ///Llamadas a funciones
    println("Captura las calificaciones...")
    cal.capturaDeCalf()
    cal.imprimirCalf()
    cal.calcularProm()
    println("Reprobados: ")
    cal.reprobados()
    println("Aprobados: ")
    cal.aprobados()
    cal.obtCalficacionMax()
    cal.obtCalificacionMin()
}