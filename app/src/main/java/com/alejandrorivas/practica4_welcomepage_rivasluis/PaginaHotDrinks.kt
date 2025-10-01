package com.alejandrorivas.practica4_welcomepage_rivasluis

import android.annotation.SuppressLint
import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.ListView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.ArrayList

class PaginaHotDrinks : AppCompatActivity() {
    var hotDrinks = ArrayList<Product>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_pagina_hot_drinks)

        agregaProductos()
        var listview: ListView = findViewById<ListView>(R.id.litView)
        var adaptador: AdaptadorProductos = AdaptadorProductos(this, hotDrinks)
        listview.adapter = adaptador
    }
        fun agregaProductos(){
            hotDrinks.add(Product("Latte", R.drawable.latte, "Coffee drink made with espresso and steamed milk", 6.0))
            hotDrinks.add(Product("Hot chocolate", R.drawable.hotchocolate, "Heated drink consisting of shaved chocolate, topped with marshmallows.", 5.0))
            hotDrinks.add(Product("Espresso", R.drawable.espresso, "Full-flavored, concentrated form of coffee.", 4.0))
            hotDrinks.add(Product("Chai Latte", R.drawable.chailatte, "Spiced tea concentrate with milk", 6.0))
            hotDrinks.add(Product("Capuccino", R.drawable.capuccino, "A cappuccino is an espresso-based coffee drink, prepared with steamed foam.", 7.0))
            hotDrinks.add(Product("American coffee", R.drawable.americano, "Espresso with hot water", 2.0))


        }
    private class AdaptadorProductos: BaseAdapter{
        var productos = ArrayList<Product>()
        var contexto: Context? = null

        constructor(context: Context, productos: ArrayList<Product>){
            this.contexto = context
            this.productos = productos
        }

        override fun getCount(): Int {
            return productos.size
        }

        override fun getItem(p0: Int): Any? {
            return productos[p0]
        }

        override fun getItemId(p0: Int): Long {
            return p0.toLong()
        }

        @SuppressLint("ViewHolder", "SetTextI18n")
        override fun getView(
            p0: Int,
            p1: View?,
            p2: ViewGroup?
        ): View? {
            var prod = productos[p0]
            var inflador = LayoutInflater.from(contexto)
            var vista = inflador.inflate(R.layout.producto_view, null)

            var imagen: ImageView = vista.findViewById(R.id.imgProducto)
            var nombre: TextView = vista.findViewById(R.id.txtNombreProducto)
            var desc: TextView = vista.findViewById(R.id.txtDescripcionProducto)
            var precio: TextView = vista.findViewById(R.id.txtPrecio)

            imagen.setImageResource(prod.image)
            nombre.text = prod.name
            desc.text = prod.description
            precio.text = "$$ ${prod.price}"
            return vista
        }

        }

    }
