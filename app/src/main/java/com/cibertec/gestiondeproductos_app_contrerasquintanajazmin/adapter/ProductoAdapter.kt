package com.cibertec.gestiondeproductos_app_contrerasquintanajazmin.adapter

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.cibertec.gestiondeproductos_app_contrerasquintanajazmin.R
import com.cibertec.gestiondeproductos_app_contrerasquintanajazmin.model.Producto
import com.google.android.material.button.MaterialButton
import com.squareup.picasso.Picasso

class ProductoAdapter (
    private var listaProductos: List<Producto>,
    private val onItemClick: (Producto, String) -> Unit
) : RecyclerView.Adapter<ProductoAdapter.ProductoViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ProductoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_producto, parent, false)
        return ProductoViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ProductoViewHolder,
        position: Int
    ) {
        val producto = listaProductos[position]
        holder.bind(producto)
    }

    override fun getItemCount(): Int {
        return listaProductos.size
    }

    @SuppressLint("NotifyDataSetChanged")
    fun actualizarLista(nuevaLista: List<Producto>) {
        listaProductos = nuevaLista
        notifyDataSetChanged()
    }

    inner class ProductoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvNombre: TextView = itemView.findViewById(R.id.tvNombre)
        private val tvPrecio: TextView = itemView.findViewById(R.id.tvPrecio)
        private val imgProducto: ImageView = itemView.findViewById(R.id.imgProducto)
        private val btnEditar: ImageButton = itemView.findViewById(R.id.btnEditar)
        private val btnEliminar: ImageButton = itemView.findViewById(R.id.btnEliminar)
        private val btnDetalles: MaterialButton = itemView.findViewById(R.id.btnDetalles)

        @SuppressLint("SetTextI18n")
        fun bind(producto: Producto) {
            tvNombre.text = producto.nombre
            tvPrecio.text = "$${"%.2f".format(producto.precio)}"

            // Cargar imagen con Picasso
            if (producto.imagenUrl.isNotEmpty()) {
                Picasso.get()
                    .load(producto.imagenUrl)
                    .resize(120, 120)
                    .centerCrop()
                    .into(imgProducto)
            } else {
                imgProducto.setImageResource(R.drawable.download)
            }

            // Configurar listeners
            btnEditar.setOnClickListener {
                onItemClick(producto, "editar")
            }

            btnEliminar.setOnClickListener {
                onItemClick(producto, "eliminar")
            }

            btnDetalles.setOnClickListener {
                onItemClick(producto, "detalles")
            }

            // Hacer toda la tarjeta clickeable para detalles
            itemView.setOnClickListener {
                onItemClick(producto, "detalles")
            }
        }
    }

}