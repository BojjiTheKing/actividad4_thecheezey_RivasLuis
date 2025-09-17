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

class PaginaCoolDrinks : AppCompatActivity() {
    var coldDrinks = ArrayList<Product>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_pagina_cool_drinks)

        agregaProductos()
        var listview: ListView = findViewById<ListView>(R.id.litView)
        var adaptador: AdaptadorProductos = AdaptadorProductos(this, coldDrinks)
        listview.adapter = adaptador
    }
        fun agregaProductos(){
            coldDrinks.add(Product("Caramel Frap",R.drawable.caramelfrap, "Caramel syrup meets coffee, milk and ice and whipped cream and buttery caramel sauce layer the love on top.", 5.0))
            coldDrinks.add(Product("Chocolate Frap", R.drawable.chocolatefrap, "Rich mocha-flavored sauce meets up with chocolaty chips, milk and ice for a blender bash.", 6.0))
            coldDrinks.add(Product("Cold Brew", R.drawable.coldbrew, "Created by steeping medium-to-coarse ground coffee in room temperature water for 12 hours or longer.", 3.0))
            coldDrinks.add(Product("Matcha Latte", R.drawable.matcha, "Leafy taste of matcha green tea powder with creamy milk and a little sugar for a flavor balance that will leave you feeling ready and raring to go.", 4.0))
            coldDrinks.add(Product("Oreo Milkshake", R.drawable.oreomilkshake, "Chocolate ice cream, and oreo cookies. Topped with whipped cream with cocoa and chocolate syrup.", 7.0))
            coldDrinks.add(Product("Peanut Milkshake", R.drawable.peanutmilkshake, "Vanilla ice cream, mixed with peanut butter and chocolate.", 7.0))

        }
    private class AdaptadorProductos: BaseAdapter{
        var productos = ArrayList<Product>()
        var contexto: Context? = null

        // El constructor ahora asigna los valores a las propiedades de la clase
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
            precio.text = "$$ ${prod.price}" // Corregí la interpolación de la cadena
            return vista
        }

        }

    }
