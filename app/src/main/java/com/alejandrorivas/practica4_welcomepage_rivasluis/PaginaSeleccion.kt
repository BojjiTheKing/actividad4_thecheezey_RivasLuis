package com.alejandrorivas.practica4_welcomepage_rivasluis

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class PaginaSeleccion : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_pagina_seleccion)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnCoolDrinks = findViewById<Button>(R.id.btnCoolDrinks)
        btnCoolDrinks.setOnClickListener {
            val intent = Intent(this, PaginaCoolDrinks::class.java)
            startActivity(intent)
        }
        val btnHotDrinks = findViewById<Button>(R.id.btnHotDrinks)
        btnHotDrinks.setOnClickListener {
            val intent = Intent(this, PaginaHotDrinks::class.java)
            startActivity(intent)
        }
        val btnSweets = findViewById<Button>(R.id.btnSweets)
        btnSweets.setOnClickListener {
            val intent = Intent(this, PaginaSweets::class.java)
            startActivity(intent)
        }
        val btnSalties = findViewById<Button>(R.id.btnSalties)
        btnSalties.setOnClickListener {
            val intent = Intent(this, PaginaSalties::class.java)
            startActivity(intent)
        }

    }
}