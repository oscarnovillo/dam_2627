package com.example.examen1evaxml.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.examen1eva.domain.modelo.Persona
import com.example.examen1evaxml.databinding.ItemPersonaBinding


class PersonaAdapter (
    val onSelectPersona : (Persona) -> Unit,

    )
    : ListAdapter<Persona, PersonaAdapter.PersonaViewHolder>(PersonaDiffCallback()) {


    var selectedId: Int? = null
        set(value) {
            if (field == value) return
            val anterior = field
            field = value
            refrescar(anterior)
            refrescar(value)
        }

    private fun refrescar(id: Int?) {
        val position = currentList.indexOfFirst { it.id == id }
        if (position != -1) notifyItemChanged(position)
    }



    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PersonaViewHolder {
        val binding = ItemPersonaBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return PersonaViewHolder(binding,onSelectPersona)
    }

    override fun onBindViewHolder(
        holder: PersonaViewHolder,
        position: Int
    ) {
        holder.bind(getItem(position))
    }


    class PersonaViewHolder(
        private val binding: ItemPersonaBinding,
        private val onSelect : (Persona) -> Unit,

        ) : RecyclerView.ViewHolder(binding.root)
    {
        fun bind(persona: Persona) {
            binding.root.setBackgroundColor(
                if (persona.id == (bindingAdapter as PersonaAdapter).selectedId) {
                    binding.root.context.getColor(android.R.color.holo_green_light)
                } else {
                    binding.root.context.getColor(android.R.color.transparent)
                }
            )

            binding.tvIniciales.text = persona.nombre.substring(0, 1).uppercase()
            binding.tvNombre.text = persona.nombre

            val numeroLibros = persona.libros.size
            binding.tvNumeroLibros.text = " $numeroLibros libros"


            binding.ivMuchosLibros.visibility = if (numeroLibros > 3) android.view.View.VISIBLE else android.view.View.GONE
            with(binding) {

                root.setOnClickListener {

                    onSelect(persona)
                }
            }
        }

    }


}

class PersonaDiffCallback : DiffUtil.ItemCallback<Persona>() {
    override fun areItemsTheSame(oldItem: Persona, newItem: Persona): Boolean =
        oldItem.id == newItem.id

    override fun areContentsTheSame(oldItem: Persona, newItem: Persona): Boolean =
        oldItem == newItem
}