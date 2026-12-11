
package com.example.version12

object RepositorioPlatos {

    private val platos = mutableListOf(
        Plato(
            id = 1,
            nombre = "Andrajos",
            descripcion = "Plato tradicional de Jaén",
            ingredientes = "Harina, agua, tomate y carne",
            preparacion = "Preparación tradicional",
            imagenResId = R.drawable.andrajos
        ),
        Plato(
            id = 2,
            nombre = "Ajoatao",
            descripcion = "Plato tradicional de Jaén",
            ingredientes = "Patata, ajo y aceite de oliva",
            preparacion = "Preparación tradicional",
            imagenResId = R.drawable.ajoatao
        ),
        Plato(
            id = 3,
            nombre = "Rin-ran",
            descripcion = "Plato típico de Jaén",
            ingredientes = "Patata, pimiento y aceite de oliva",
            preparacion = "Preparación tradicional",
            imagenResId = R.drawable.rinran
        ),
        Plato(
            id = 4,
            nombre = "Gachamiga",
            descripcion = "Plato tradicional serrano",
            ingredientes = "Harina, agua y aceite de oliva",
            preparacion = "Preparación tradicional",
            imagenResId = R.drawable.gachamiga
        ),
        Plato(
            id = 5,
            nombre = "Pipirrana",
            descripcion = "Ensalada tradicional jiennense",
            ingredientes = "Tomate, pimiento y aceite de oliva",
            preparacion = "Preparación tradicional",
            imagenResId = R.drawable.pipirrana
        )
    )

    fun obtenerPlatos(): List<Plato> {
        return platos
    }

    fun obtenerPlato(id: Int): Plato? {
        return platos.find { it.id == id }
    }

    fun añadirPlato(
        nombre: String,
        descripcion: String,
        ingredientes: String,
        preparacion: String,
        imagenResId: Int?
    ) {
        val nuevoId = (platos.maxOfOrNull { it.id } ?: 0) + 1

        platos.add(
            Plato(
                id = nuevoId,
                nombre = nombre,
                descripcion = descripcion,
                ingredientes = ingredientes,
                preparacion = preparacion,
                imagenResId = imagenResId
            )
        )
    }

    fun editarPlato(plato: Plato) {
        val indice = platos.indexOfFirst { it.id == plato.id }

        if (indice != -1) {
            platos[indice] = plato
        }
    }

    fun eliminarPlato(id: Int) {
        platos.removeAll { it.id == id }
    }
}
