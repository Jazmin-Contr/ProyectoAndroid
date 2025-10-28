package com.cibertec.gestiondeproductos_app_contrerasquintanajazmin.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "productos")
data class Producto (
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nombre: String,
    val precio: Double,
    val descripcion: String,
    val imagenUrl: String,
    val categoria: String
)