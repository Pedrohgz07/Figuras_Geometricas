package com.example.triangulo4a.Presentador

import com.example.triangulo4a.Contratos.ContratoCirculo
import com.example.triangulo4a.Contratos.ContratoTrapecio
import com.example.triangulo4a.Modelo.CirculoModelo
import com.example.triangulo4a.Modelo.TrapecioModelo

class TrapecioPresentador (private val  vista: ContratoTrapecio.Vista): ContratoTrapecio {
    private val  modelo: ContratoTrapecio.Modelo = TrapecioModelo();

    override fun calcularArea(baseMayor: Float, baseMenor: Float, altura: Float) {
        if (!modelo.valida(baseMayor, baseMenor, altura, 1f, 1f)) {
            vista.showError("Datos inválidos. Verifica los valores.")
            return
        }
        val area = modelo.area(baseMayor, baseMenor, altura)
        vista.showArea(area)
    }

    override fun calcularPerimetro(baseMayor: Float, baseMenor: Float, lado1: Float, lado2: Float) {
        if (!modelo.valida(baseMayor, baseMenor, 1f, lado1, lado2)) {
            vista.showError("Datos inválidos. Verifica los valores.")
            return
        }
        val perimetro = modelo.perimetro(baseMayor, baseMenor, lado1, lado2)
        vista.showPerimetro(perimetro)
    }
}