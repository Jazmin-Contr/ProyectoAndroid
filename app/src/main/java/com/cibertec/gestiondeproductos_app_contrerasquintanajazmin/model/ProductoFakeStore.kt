package com.cibertec.gestiondeproductos_app_contrerasquintanajazmin.model

data class ProductoFakeStore(
    val id: Int,
    val title: String,
    val price: Double,
    val description: String,
    val category: String,
    val image: String,
    val rating: Rating
) {
    // Función para convertir a tu modelo Producto
    fun toProducto(): Producto {
        return Producto(
            id = id,
            nombre = title,
            precio = price,
            descripcion = description,
            imagenUrl = image,
            categoria = mapCategoryToBeauty(category)
        )
    }

    // Mapear categorías de FakeStore a categorías de belleza
    private fun mapCategoryToBeauty(originalCategory: String): String {
        return when (originalCategory.lowercase()) {
            "electronics" -> "tecnologia_belleza"
            "jewelery" -> "accesorios_belleza"
            "men's clothing" -> "cuidado_cabello"
            "women's clothing" -> "cuidado_piel"
            else -> "otros"
        }
    }
}

data class Rating(
    val rate: Double,
    val count: Int
)