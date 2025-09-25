package com.example.rectangulomvp_4b.contract

interface rectangulocontract {

        interface RectangulitoView
        {
            fun ShowArea(area:Float)

            fun ShowPeri(perimetro:Float)
            fun ShowError()
        }
        interface RectanguloModel
        {
            fun calcularArea(lado1:Float,lado2:Float):Float
            fun calcularPerimetro(lado1:Float,lado2:Float):Float
            fun validarRectangulo(lado1:Float,lado2:Float):Boolean

        }

        interface RectangulitoPresenter
        {
            fun calcularArea(lado1:Float,lado2:Float)
            fun calcularPerimetro(lado1:Float,lado2:Float)

        }


    }