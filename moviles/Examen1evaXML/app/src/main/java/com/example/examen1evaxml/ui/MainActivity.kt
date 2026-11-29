package com.example.examen1evaxml.ui

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.examen1eva.di.CrearObjetos
import com.example.examen1eva.domain.modelo.Libro
import com.example.examen1eva.ui.MainViewModel
import com.example.examen1eva.ui.MainViewModelFactory
import com.example.examen1evaxml.R
import com.example.examen1evaxml.databinding.ActivityMainBinding
import kotlinx.coroutines.launch
import kotlin.getValue

class MainActivity : AppCompatActivity() {

    private val binding : ActivityMainBinding by lazy { ActivityMainBinding.inflate(layoutInflater) }


    private val viewModel : MainViewModel by viewModels {
        MainViewModelFactory(
            cargarPersonasUseCase = CrearObjetos.cargarPersonasUseCase(),
            cargarLibrosUseCase = CrearObjetos.cargarLibrosUseCase(),
            borrarPersonaUseCase = CrearObjetos.borrarPersonaUseCase(),
            addLibroToPersonaUseCase = CrearObjetos.addLibroToPersonaUseCase(),
            borrarLibroUserCase = CrearObjetos.borrarLibroUseCase(),
            changeLibroLeidoUseCase = CrearObjetos.changeLibroLeidoUseCase(),
        )
    }

    private lateinit var adapterPersona : PersonaAdapter
    private lateinit var adapterLibro : LibroAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        configRecyclerView()

        configEvents()

        observarState()

    }

    private fun configEvents() {
        binding.btnBorrarPersona.setOnClickListener {
            viewModel.onBorrarPersona(viewModel.state.value.personaSeleccionada?.id)
        }
        binding.btnAnadirLibro.setOnClickListener {
            val libro = Libro(
                titulo = binding.etTitulo.text.toString(),
                autor = binding.etAutor.text.toString(),
                leido = binding.cbLeido.isChecked,
                genero = binding.rgGenero.checkedRadioButtonId.let { id ->
                    when (id) {
                        R.id.rbFantasia -> "Fantasía"
                        R.id.rbCienciaFiccion -> "Ciencia ficción"
                        R.id.rbAventura -> "Aventura"
                        else -> "Fantasía"
                    }
                }
            )
            viewModel.onAddLibro(libro, viewModel.state.value.personaSeleccionada)
        }
    }

    private fun observarState() {

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.state.collect { state ->

                    with(binding) {
                        adapterPersona.selectedId = state.personaSeleccionada?.id
                        adapterPersona.submitList(state.personas)

                        adapterLibro.selectedId = state.libroSeleccionadoId
                        adapterLibro.submitList(state.libros)


                        if (state.libros.isEmpty()) {
                            tvSinLibros.visibility = View.VISIBLE
                            tvLibros.visibility = View.GONE
                            tvContador.visibility = View.GONE
                        } else {
                            tvSinLibros.visibility = View.GONE
                            tvLibros.visibility = View.VISIBLE
                            tvContador.visibility = View.VISIBLE
                            tvLibros.text =
                                "Libros de ${state.personaSeleccionada?.nombre ?: ""}"
                            tvContador.text = "${state.libros.size} libros"

                        }




                        state.mensaje.let { mensaje ->
                            mensaje?.let {
                                Toast.makeText(this@MainActivity, it, Toast.LENGTH_SHORT).show()
                                viewModel.limpiarError()
                            }

                        }

                        if (state.limpiarFormulario)
                        {
                            // Limpiar el formulario
                            binding.etTitulo.text?.clear()
                            binding.etAutor.text?.clear()
                            binding.cbLeido.isChecked = true
                            binding.rgGenero.check(R.id.rbFantasia)
                            binding.etTitulo.requestFocus()
                            viewModel.noLimpiarFomulario()
                        }
                        btnBorrarPersona.visibility =
                            if (state.personaSeleccionada != null) {
                                View.VISIBLE
                            } else {
                                View.GONE
                            }
                    }
                }
            }
        }

    }

    private fun configRecyclerView() {
        adapterPersona = PersonaAdapter { persona ->
            viewModel.seleccionarPersona(persona)
        }
        binding.rvPersonas.adapter = adapterPersona
        binding.rvPersonas.layoutManager = LinearLayoutManager(
             this,LinearLayoutManager.HORIZONTAL, false
        )

        adapterLibro = LibroAdapter(
            onSelectLibro = { libro ->
                viewModel.onLibroSeleccionado(libro)
            },
            onBorrarLibro = { libro ->
                viewModel.onBorrarLibro(
                    libro
                )
            },
            onChangeLeidoLibro = { libro ->
                viewModel.onChangeLibroLeido(
                    libro
                )
            }
        )
        binding.rvLibros.adapter = adapterLibro
        binding.rvLibros.layoutManager = LinearLayoutManager(
            this, LinearLayoutManager.VERTICAL, false
        )

    }
}