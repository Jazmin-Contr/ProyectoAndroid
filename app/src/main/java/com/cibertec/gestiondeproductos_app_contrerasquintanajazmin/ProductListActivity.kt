package com.cibertec.gestiondeproductos_app_contrerasquintanajazmin

import android.os.Bundle
import android.widget.ImageButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.cibertec.gestiondeproductos_app_contrerasquintanajazmin.adapter.ProductoAdapter
import com.cibertec.gestiondeproductos_app_contrerasquintanajazmin.model.Producto
import com.cibertec.gestiondeproductos_app_contrerasquintanajazmin.network.RetrofitClient
import com.google.android.material.floatingactionbutton.FloatingActionButton
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ProductListActivity : AppCompatActivity() {

    private lateinit var recyclerProductos: RecyclerView
    private lateinit var fabAdd: FloatingActionButton
    private lateinit var btnMenu: ImageButton
    private lateinit var adapter: ProductoAdapter
    private val listaProductos = mutableListOf<Producto>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_product_list)

        initViews()
        setupRecyclerView()
        setupClickListeners()
        cargarProductosDeApi()

    }

    private fun initViews() {
        recyclerProductos = findViewById(R.id.recyclerProductos)
        fabAdd = findViewById(R.id.fabAdd)
        btnMenu = findViewById(R.id.btnMenu)
    }

    private fun setupRecyclerView() {
        adapter = ProductoAdapter(listaProductos) { producto, accion ->
            when (accion) {
                "editar" -> editarProducto(producto)
                "eliminar" -> eliminarProducto(producto)
                "detalles" -> verDetalles(producto)
            }
        }

        recyclerProductos.layoutManager = LinearLayoutManager(this)
        recyclerProductos.adapter = adapter
    }

    private fun setupClickListeners() {
        fabAdd.setOnClickListener {
            // Para agregar producto local (ya que FakeStore es de solo lectura en free)
            agregarProductoLocal()
        }

        btnMenu.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
    }

    private fun cargarProductosDeApi() {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                // Se puede cambiar entre estas opciones:
                // val response = RetrofitClient.instance.getProductosJewelery()
                // val response = RetrofitClient.instance.getProductosElectronics()
                val response = RetrofitClient.instance.getTodosProductos()

                withContext(Dispatchers.Main) {
                    if (response.isSuccessful) {
                        response.body()?.let { productosFakeStore ->
                            listaProductos.clear()
                            // Convertir productos de FakeStore a tu modelo
                            val productosConvertidos = productosFakeStore.map { it.toProducto() }
                            listaProductos.addAll(productosConvertidos)
                            adapter.actualizarLista(listaProductos)

                            Toast.makeText(
                                this@ProductListActivity,
                                "Cargados ${productosConvertidos.size} productos",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    } else {
                        Toast.makeText(
                            this@ProductListActivity,
                            "Error al cargar productos: ${response.code()}",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(
                        this@ProductListActivity,
                        "Error de conexión: ${e.message}",
                        Toast.LENGTH_SHORT
                    ).show()
                    // Cargar datos de ejemplo si hay error
                    cargarProductosEjemplo()
                }
            }
        }
    }

    private fun cargarProductosEjemplo() {
        // Productos de ejemplo por si falla la API
        val productosEjemplo = listOf(
            Producto(
                id = 1,
                nombre = "Crema Hidratante Facial",
                precio = 25.99,
                descripcion = "Hidratación profunda para todo tipo de piel",
                imagenUrl = "https://fakestoreapi.com/img/81fPKd-2AYL._AC_SL1500_.jpg",
                categoria = "skincare"
            ),
            Producto(
                id = 2,
                nombre = "Shampoo Reconstrucción",
                precio = 18.50,
                descripcion = "Reparación intensiva para cabello dañado",
                imagenUrl = "https://fakestoreapi.com/img/71-3HjGNDUL._AC_SY879._SX._UX._SY._UY_.jpg",
                categoria = "haircare"
            )
        )

        listaProductos.clear()
        listaProductos.addAll(productosEjemplo)
        adapter.actualizarLista(listaProductos)
    }

    private fun agregarProductoLocal() {
        // Crear un producto local (no se enviará a FakeStore)
        val nuevoProducto = Producto(
            id = listaProductos.size + 100, // IDs altos para evitar conflictos
            nombre = "Producto Local",
            precio = 15.99,
            descripcion = "Producto agregado localmente",
            imagenUrl = "https://fakestoreapi.com/img/61pHAEJ4NML._AC_UX679_.jpg",
            categoria = "skincare"
        )

        listaProductos.add(0, nuevoProducto) // Agregar al inicio
        adapter.actualizarLista(listaProductos)
        Toast.makeText(this, "Producto agregado localmente", Toast.LENGTH_SHORT).show()
    }

    private fun editarProducto(producto: Producto) {
        Toast.makeText(this, "Editar: ${producto.nombre}", Toast.LENGTH_SHORT).show()
    }

    private fun eliminarProducto(producto: Producto) {
        androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle("Eliminar Producto")
            .setMessage("¿Estás seguro de eliminar ${producto.nombre}?")
            .setPositiveButton("Eliminar") { dialog, which ->
                eliminarProductoDeLista(producto)
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    private fun eliminarProductoDeLista(producto: Producto) {
        listaProductos.remove(producto)
        adapter.actualizarLista(listaProductos)
        Toast.makeText(this, "Producto eliminado localmente", Toast.LENGTH_SHORT).show()
    }

    private fun verDetalles(producto: Producto) {
        Toast.makeText(this, "Detalles: ${producto.nombre}\nPrecio: $${producto.precio}", Toast.LENGTH_LONG).show()
    }

}