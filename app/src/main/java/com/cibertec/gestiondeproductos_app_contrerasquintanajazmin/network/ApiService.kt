package com.cibertec.gestiondeproductos_app_contrerasquintanajazmin.network

import com.cibertec.gestiondeproductos_app_contrerasquintanajazmin.model.Producto
import com.cibertec.gestiondeproductos_app_contrerasquintanajazmin.model.ProductoFakeStore
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface ApiService {

    // Obtiene todos los productos
    @GET("products")
    suspend fun getTodosProductos(): Response<List<ProductoFakeStore>>

    // Obtiene productos por categoría
    @GET("products/category/electronics")
    suspend fun getProductosElectronics(): Response<List<ProductoFakeStore>>

    // Obtiene productos de joyería
    @GET("products/category/jewelery")
    suspend fun getProductosJewelery(): Response<List<ProductoFakeStore>>

    // Obtiene un producto específico por ID
    @GET("products/{id}")
    suspend fun getProductoPorId(@Path("id") id: Int): Response<ProductoFakeStore>

    // Agregar nuevo producto
    @POST("products")
    suspend fun crearProducto(@Body producto: ProductoFakeStore): Response<ProductoFakeStore>

}