package com.example.version12.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.version12.AdaptadorPlatos
import com.example.version12.Plato
import com.example.version12.RepositorioPlatos
import com.example.version12.R
import com.example.version12.dialogos.PlatoDialogFragment
import com.google.android.material.floatingactionbutton.FloatingActionButton

class PlatosFragment : Fragment() {

    private lateinit var adaptador: AdaptadorPlatos

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        parentFragmentManager.setFragmentResultListener(
            "resultadoPlato",
            this
        ) { _, bundle ->

            val id = bundle.getInt("id")
            val nombre = bundle.getString("nombre") ?: ""
            val descripcion = bundle.getString("descripcion") ?: ""
            val ingredientes = bundle.getString("ingredientes") ?: ""
            val preparacion = bundle.getString("preparacion") ?: ""
            val nombreImagen = bundle.getString("imagen") ?: ""

            val imagen = if (nombreImagen.isNotEmpty()) {
                resources.getIdentifier(
                    nombreImagen,
                    "drawable",
                    requireContext().packageName
                ).takeIf { it != 0 }
            } else {
                if (id == -1) null
                else RepositorioPlatos.obtenerPlato(id)?.imagenResId
            }

            if (id == -1) {
                RepositorioPlatos.añadirPlato(
                    nombre,
                    descripcion,
                    ingredientes,
                    preparacion,
                    imagen
                )
            } else {
                RepositorioPlatos.editarPlato(
                    Plato(
                        id,
                        nombre,
                        descripcion,
                        ingredientes,
                        preparacion,
                        imagen
                    )
                )
            }

            actualizarLista()
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_platos, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recycler = view.findViewById<RecyclerView>(R.id.recyclerPlatos)
        val fab = view.findViewById<FloatingActionButton>(R.id.fabAñadir)

        recycler.layoutManager = LinearLayoutManager(requireContext())

        adaptador = AdaptadorPlatos(
            RepositorioPlatos.obtenerPlatos(),
            true,
            { plato ->
                PlatoDialogFragment.newInstance(plato)
                    .show(parentFragmentManager, "editarPlato")
            },
            { plato ->
                AlertDialog.Builder(requireContext())
                    .setTitle("Eliminar plato")
                    .setMessage("¿Quieres eliminar ${plato.nombre}?")
                    .setPositiveButton("Eliminar") { _, _ ->
                        RepositorioPlatos.eliminarPlato(plato.id)
                        actualizarLista()
                    }
                    .setNegativeButton("Cancelar", null)
                    .show()
            },
            { plato ->
                Toast.makeText(
                    requireContext(),
                    plato.nombre,
                    Toast.LENGTH_SHORT
                ).show()
            }
        )

        recycler.adapter = adaptador

        fab.setOnClickListener {
            PlatoDialogFragment.newInstance(null)
                .show(parentFragmentManager, "nuevoPlato")
        }
    }

    private fun actualizarLista() {
        if (::adaptador.isInitialized) {
            adaptador.actualizarLista(RepositorioPlatos.obtenerPlatos())
        }
    }

    override fun onResume() {
        super.onResume()

        if (::adaptador.isInitialized) {
            actualizarLista()
        }
    }
}
