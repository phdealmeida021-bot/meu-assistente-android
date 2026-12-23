package com.meuassistente.android

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(24, 24, 24, 24)
        layout.setBackgroundColor(Color.WHITE)

        val titulo = TextView(this)
        titulo.text = "MEU ASSISTENTE"
        titulo.textSize = 28f
        titulo.setTextColor(Color.BLACK)
        titulo.gravity = Gravity.CENTER

        val descricao = TextView(this)
        descricao.text = "Seu assistente inteligente para Android!"
        descricao.textSize = 18f
        descricao.setTextColor(Color.DKGRAY)
        descricao.gravity = Gravity.CENTER

        layout.addView(titulo)
        layout.addView(descricao)

        setContentView(layout)
    }
}
