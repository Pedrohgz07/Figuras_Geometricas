package com.example.triangulo4a.Contratos

interface ContratoTrapecio {

    interface Modelo {
        fun area(baseMayor: Float, baseMenor: Float, altura: Float): Float
        fun perimetro(baseMayor: Float, baseMenor: Float, lado1: Float, lado2: Float): Float
        fun valida(baseMayor: Float, baseMenor: Float, altura: Float, lado1: Float, lado2: Float): Boolean
    }

    interface Vista {
        fun showArea(area: Float)
        fun showPerimetro(perimetro: Float)
        fun showError(msg: String)
    }

    interface Presentador {
        fun calcularArea(baseMayor: Float, baseMenor: Float, altura: Float)
        fun calcularPerimetro(baseMayor: Float, baseMenor: Float, lado1: Float, lado2: Float)
    }

    annotation class ModeloTrapecio

    fun calcularPerimetro(baseMayor: Float, baseMenor: Float, lado1: Float, lado2: Float)
    fun calcularArea(baseMayor: Float, baseMenor: Float, altura: Float)
}