package com.example.examen1evaxml.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.examen1eva.domain.modelo.Libro
import com.example.examen1evaxml.databinding.ItemLibroBinding


class LibroAdapter (
    val onSelectLibro : (Libro) -> Unit,
    val onBorrarLibro : (Libro) -> Unit,
    val onChangeLeidoLibro : (Libro) -> Unit,

    )
    : ListAdapter<Libro, LibroAdapter.LibroViewHolder>(LibroDiffCallback()) {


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
    ): LibroViewHolder {
        val binding = ItemLibroBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return LibroViewHolder(binding,onSelectLibro,onBorrarLibro,onChangeLeidoLibro)
    }

    override fun onBindViewHolder(
        holder: LibroViewHolder,
        position: Int
    ) {
        holder.bind(getItem(position))
    }


    class LibroViewHolder(
        private val binding: ItemLibroBinding,
        private val onSelect : (Libro) -> Unit,
        val onBorrarLibro : (Libro) -> Unit,
        val onChangeLeidoLibro : (Libro) -> Unit,

        ) : RecyclerView.ViewHolder(binding.root)
    {
        fun bind(libro: Libro) {
            binding.root.setBackgroundColor(
                if (libro.id == (bindingAdapter as LibroAdapter).selectedId) {
                    binding.root.context.getColor(android.R.color.holo_green_light)
                } else {
                    binding.root.context.getColor(android.R.color.transparent)
                }
            )


            with(binding) {

                tvAutorLibro.text = libro.autor
                tvTituloLibro.text = libro.titulo
                tvGenero.text = libro.genero
                tvEstadoLectura.text = if (libro.leido) "Leído" else "No leído"

                btnBorrarLibro.visibility = if (libro.id == (bindingAdapter as LibroAdapter).selectedId) android.view.View.VISIBLE else android.view.View.GONE
                btnCheckLibro.visibility = if (libro.id == (bindingAdapter as LibroAdapter).selectedId) android.view.View.VISIBLE else android.view.View.GONE

                btnBorrarLibro.setOnClickListener {
                    onBorrarLibro(libro)
                }

                btnCheckLibro.setOnClickListener {
                    onChangeLeidoLibro(libro)
                }

                root.setOnClickListener {

                    onSelect(libro)
                }
            }
        }

    }


}

class LibroDiffCallback : DiffUtil.ItemCallback<Libro>() {
    override fun areItemsTheSame(oldItem: Libro, newItem: Libro): Boolean =
        oldItem.id == newItem.id

    override fun areContentsTheSame(oldItem: Libro, newItem: Libro): Boolean =
        oldItem == newItem
}