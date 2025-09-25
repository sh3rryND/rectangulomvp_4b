package com.example.rectangulomvp_4b.presenter

import com.example.rectangulomvp_4b.contract.rectangulocontract
import com.example.rectangulomvp_4b.model.RectangulitoModel


class RectanguloPresenter(private val vista: rectangulocontract.RectangulitoView)
    : rectangulocontract.RectangulitoPresenter {

    private val modelo: rectangulocontract.RectanguloModel = RectangulitoModel()

    override fun calcularArea(lado1: Float, lado2: Float) {
        if (modelo.validarRectangulo(lado1, lado2)) {
            val area = modelo.calcularArea(lado1, lado2)
            vista.ShowArea(area)
        } else {
            vista.ShowError()
        }
    }

    override fun calcularPerimetro(lado1: Float, lado2: Float) {
        if (modelo.validarRectangulo(lado1, lado2)) {
            val peri = modelo.calcularPerimetro(lado1, lado2)
            vista.ShowPeri(perimetro = peri)
        } else {
            vista.ShowError()
        }
    }
}
