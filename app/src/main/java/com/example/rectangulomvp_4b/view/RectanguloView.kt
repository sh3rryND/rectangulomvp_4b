package com.example.rectangulomvp_4b.view

import com.example.rectangulomvp_4b.contract.rectangulocontract

class RectanguloView: rectangulocontract.RectangulitoView {

    private lateinit var presenterr: rectangulocontract.RectangulitoPresenter

    fun setpresenter(presentador: rectangulocontract.RectangulitoPresenter){ presenterr= presentador}

    fun inicio() {
        println("------calculadora de Rectangulo-----")
        println("captura el ldo1")
        val l1 = readln().toFloat()
        println("captura el ldo2")
        val l2 = readln().toFloat()

        print("----menucito----\n[1] calcular area...\n[2] calcular perimetro...\n[3] salir")
        val opcion: String= readln()
        when(opcion)
        {

            "1"->presenterr.calcularArea(l1,l2)
            "2-"->presenterr.calcularPerimetro(l1,l2)
            "3"->return

        }


    }

    override fun ShowArea(area: Float) {
        println("el area del rectangulo es: ${area} m2")
    }

    override fun ShowPeri(perimetro: Float) {
        println("el perimetro del rectangulo es: ${perimetro} ")
    }

    override fun ShowError() {
        println("los lados no corresponden al rectangulo")
    }

}