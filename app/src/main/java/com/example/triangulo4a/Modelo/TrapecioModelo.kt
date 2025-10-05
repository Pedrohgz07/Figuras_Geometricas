package com.example.triangulo4a.Modelo
import com.example.triangulo4a.Contratos.ContratoTrapecio
import kotlin.math.sqrt
class TrapecioModelo: ContratoTrapecio.Modelo {
    override fun valida(baseMayor: Float, baseMenor: Float, altura: Float, lado1: Float, lado2: Float): Boolean {
        return baseMayor > 0 && baseMenor > 0 && altura > 0 && lado1 > 0 && lado2 > 0
    }

    override fun area(baseMayor: Float, baseMenor: Float, altura: Float): Float {
        return ((baseMayor + baseMenor) / 2) * altura
    }

    override fun perimetro(baseMayor: Float, baseMenor: Float, lado1: Float, lado2: Float): Float {
        return baseMayor + baseMenor + lado1 + lado2
    }
}