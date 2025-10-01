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

class PaginaSweets : AppCompatActivity() {
    var sweets = ArrayList<Product>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_pagina_sweets)

        agregaProductos()
        var listview: ListView = findViewById<ListView>(R.id.litView)
        var adaptador: AdaptadorProductos = AdaptadorProductos(this, sweets)
        listview.adapter = adaptador
    }
        fun agregaProductos(){
            sweets.add(Product("Blueberry cake", R.drawable.blueberrycake, "Vanilla cake flavor, topped with cheese topping and blueberries.", 6.0))
            sweets.add(Product("Chocolate cupcake", R.drawable.chocolatecupcake, "Chocolate cupcakes topped with butter cream and cherries", 3.0))
            sweets.add(Product("Lemon tartalette", R.drawable.lemontartalette, "Pastry shell with a lemon flavored filling", 4.0))
            sweets.add(Product("Red Velvet cake", R.drawable.redvelvetcake, "Soft, moist, buttery cake topped with an easy cream cheese frosting.", 6.0))
            sweets.add(Product("Cherry cheesecake", R.drawable. strawberrycheesecake, "This cherry topped cheesecake is positively creamy and delicious and will be your new favorite dessert.", 7.0))
            sweets.add(Product("Tiramisu", R.drawable.tiramisu, "Coffee-flavored Italian dessert", 6.0))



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
