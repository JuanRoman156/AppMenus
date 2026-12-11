package com.example.version12.dialogos

import android.app.Dialog
import android.os.Bundle
import android.view.ViewGroup
import android.widget.EditText
import android.widget.LinearLayout
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.DialogFragment
import com.example.version12.Plato

class PlatoDialogFragment : DialogFragment() {

    companion object {

        fun newInstance(plato: Plato?): PlatoDialogFragment {
            val fragment = PlatoDialogFragment()
            val args = Bundle()

            args.putInt("id", plato?.id ?: -1)
            args.putString("nombre", plato?.nombre ?: "")
            args.putString("descripcion", plato?.descripcion ?: "")
            args.putString("ingredientes", plato?.ingredientes ?: "")
            args.putString("preparacion", plato?.preparacion ?: "")
            args.putInt("imagen", plato?.imagenResId ?: 0)

            fragment.arguments = args
            return fragment
        }
    }

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {

        val args = requireArguments()

        val layout = LinearLayout(requireContext())
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(45, 20, 45, 10)

        fun crearCampo(valor: String, pista: String): EditText {
            val campo = EditText(requireContext())
            campo.setText(valor)
            campo.hint = pista
            layout.addView(
                campo,
                ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
                )
            )
            return campo
        }

        val nombre = crearCampo(
            args.getString("nombre") ?: "",
            "Nombre del plato"
        )

        val descripcion = crearCampo(
            args.getString("descripcion") ?: "",
            "Descripción"
        )

        val ingredientes = crearCampo(
            args.getString("ingredientes") ?: "",
            "Ingredientes"
        )

        val preparacion = crearCampo(
            args.getString("preparacion") ?: "",
            "Preparación"
        )

        val imagen = crearCampo(
            "",
            "Nombre de imagen en drawable (opcional)"
        )

        return AlertDialog.Builder(requireContext())
            .setTitle(
                if (args.getInt("id") == -1) "Nuevo plato"
                else "Editar plato"
            )
            .setView(layout)
            .setPositiveButton("Guardar", null)
            .setNegativeButton("Cancelar", null)
            .create()
            .also { dialog ->

                dialog.setOnShowListener {
                    dialog.getButton(AlertDialog.BUTTON_POSITIVE)
                        .setOnClickListener {

                            val nombreTexto = nombre.text.toString().trim()
                            val descripcionTexto = descripcion.text.toString().trim()
                            val ingredientesTexto = ingredientes.text.toString().trim()
                            val preparacionTexto = preparacion.text.toString().trim()

                            if (
                                nombreTexto.isEmpty() ||
                                descripcionTexto.isEmpty() ||
                                ingredientesTexto.isEmpty() ||
                                preparacionTexto.isEmpty()
                            ) {
                                nombre.error = "Completa este campo"
                                return@setOnClickListener
                            }

                            val resultado = Bundle()

                            resultado.putInt("id", args.getInt("id"))
                            resultado.putString("nombre", nombreTexto)
                            resultado.putString("descripcion", descripcionTexto)
                            resultado.putString("ingredientes", ingredientesTexto)
                            resultado.putString("preparacion", preparacionTexto)
                            resultado.putString(
                                "imagen",
                                imagen.text.toString().trim()
                            )

                            parentFragmentManager.setFragmentResult(
                                "resultadoPlato",
                                resultado
                            )

                            dialog.dismiss()
                        }
                }
            }
    }
}
