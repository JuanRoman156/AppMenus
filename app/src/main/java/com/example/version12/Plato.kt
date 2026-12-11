package com.example.version12

data class Plato(
    var id: Int,
    var nombre: String,
    var descripcion: String,
    var ingredientes: String,
    var preparacion: String,
    var imagenResId: Int? = null
)
