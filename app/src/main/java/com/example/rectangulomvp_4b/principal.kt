package com.example.rectangulomvp_4b

import com.example.rectangulomvp_4b.presenter.RectanguloPresenter
import com.example.rectangulomvp_4b.view.RectanguloView

fun main()
{
    var obj= RectanguloView()

    var presentador= RectanguloPresenter(vista= obj)
    obj.setpresenter(presentador)
    obj.inicio()
}