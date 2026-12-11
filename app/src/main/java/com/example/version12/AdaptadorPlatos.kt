package com.example.version12

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class AdaptadorPlatos(
    private var listaPlatos: List<Plato>,
    private val mostrarAcciones: Boolean,
    private val onEditar: (Plato) -> Unit,
    private val onEliminar: (Plato) -> Unit,
    private val onSeleccionar: (Plato) -> Unit,
    private val horizontal: Boolean = false
) : RecyclerView.Adapter<AdaptadorPlatos.PlatoViewHolder>() {

    class PlatoViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imagen: ImageView = view.findViewById(R.id.imgPlato)
        val nombre: TextView = view.findViewById(R.id.txtNombrePlato)
        val descripcion: TextView = view.findViewById(R.id.txtDescripcionPlato)
        val btnEditar: Button = view.findViewById(R.id.btnEditar)
        val btnEliminar: Button = view.findViewById(R.id.btnEliminar)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PlatoViewHolder {
        val layout = if (horizontal) {
            R.layout.item_plato_horizontal
        } else {
            R.layout.item_plato
        }

        val view = LayoutInflater.from(parent.context)
            .inflate(layout, parent, false)

        return PlatoViewHolder(view)
    }

    override fun onBindViewHolder(holder: PlatoViewHolder, position: Int) {
        val plato = listaPlatos[position]

        holder.nombre.text = plato.nombre
        holder.descripcion.text = plato.descripcion

        if (plato.imagenResId != null) {
            holder.imagen.setImageResource(plato.imagenResId!!)
        } else {
            holder.imagen.setImageResource(android.R.drawable.ic_menu_gallery)
        }

        holder.btnEditar.visibility =
            if (mostrarAcciones) View.VISIBLE else View.GONE

        holder.btnEliminar.visibility =
            if (mostrarAcciones) View.VISIBLE else View.GONE

        holder.btnEditar.setOnClickListener {
            onEditar(plato)
        }

        holder.btnEliminar.setOnClickListener {
            onEliminar(plato)
        }

        holder.itemView.setOnClickListener {
            onSeleccionar(plato)
        }
    }

    override fun getItemCount(): Int = listaPlatos.size

    fun actualizarLista(nuevaLista: List<Plato>) {
        listaPlatos = nuevaLista
        notifyDataSetChanged()
    }
}
