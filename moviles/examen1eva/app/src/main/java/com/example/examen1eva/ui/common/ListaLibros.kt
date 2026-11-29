package com.example.examen1eva.ui.common

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckBox
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.Book
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableIntState
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.examen1eva.domain.modelo.Libro
import com.example.examen1eva.ui.theme.BibliotecaTheme
import com.example.examen1eva.ui.theme.PurpleDark
import com.example.examen1eva.ui.theme.PurpleLight


@Composable
fun ListaLibros(
    nombrePersona: String? = null,
    libros: List<Libro>?,
    libroSeleccionado: MutableIntState = rememberSaveable { mutableIntStateOf(-1) },
    onCambiarLeido: (Libro) -> Unit,
    onBorrarLibro: (Libro) -> Unit,
    modifier: Modifier = Modifier
) {

    if (libros.isNullOrEmpty()) {
        Box(
            modifier = modifier
                .fillMaxWidth(),

            contentAlignment = Alignment.Center
        ) {
            Text(
                if (nombrePersona == null)
                    "Selecciona una persona"
                else
                    "No hay libros",
                color = PurpleLight,
                fontSize = 18.sp
            )
        }
    } else {
        Column(
            modifier = modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Outlined.AutoStories,
                    contentDescription = null,
                    tint = PurpleDark,
                    modifier = Modifier
                        .size(34.dp)
                        .padding(8.dp)
                )
                Text(
                    "Libros de $nombrePersona",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = PurpleDark,
                    modifier = Modifier.weight(1f)
                )

                Text(
                    "${libros.size} libros",
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .background(
                            color = MaterialTheme.colorScheme.primaryContainer,
                            shape = RoundedCornerShape(50)   // píldora
                        )
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                )
            }

            Spacer(Modifier.height(6.dp))


            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxSize(),
                verticalArrangement =
                    Arrangement.spacedBy(6.dp)
            ) {
                items(items = libros, key = { it.id }) { libro ->

                    val seleccionado =
                        libro.id == libroSeleccionado.value

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                libroSeleccionado.value =
                                    if (seleccionado) -1
                                    else libro.id
                            },
                        colors = CardDefaults.cardColors(
                            containerColor =
                                if (seleccionado)
                                    PurpleLight
                                else MaterialTheme.colorScheme.surface
                        ),
                        border = if (seleccionado)
                            BorderStroke(2.dp, MaterialTheme.colorScheme.primary)
                        else BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(8.dp),
                            verticalAlignment =
                                Alignment.CenterVertically
                        ) {

                            Icon(
                                Icons.Outlined.Book,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(34.dp)
                            )

                            Spacer(Modifier.width(5.dp))

                            Column(
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(
                                    libro.titulo,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    fontSize = 12.sp,
                                    lineHeight = 14.sp,
                                    maxLines = 1
                                )

                                Text(
                                    libro.autor,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontSize = 10.sp,
                                    lineHeight = 12.sp,
                                    maxLines = 1
                                )

                                Row(
                                    verticalAlignment =
                                        Alignment.CenterVertically
                                ) {

                                    Text(
                                        if (libro.leido)
                                            "✓ Leído"
                                        else
                                            "○ No leído",
                                        fontSize = 8.sp,
                                        lineHeight = 10.sp,
                                        color = MaterialTheme.colorScheme.primary
                                    )


                                    Spacer(Modifier.width(8.dp))

                                    Text(
                                        libro.genero,
                                        fontSize = 8.sp,
                                        lineHeight = 10.sp,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }

                            if (seleccionado) {
                                IconButton(
                                    onClick = {
                                        onCambiarLeido(libro)
                                    }
                                ) {
                                    Icon(
                                        Icons.Filled.CheckBox,
                                        contentDescription = "Leer libro",
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }
                                IconButton(
                                    onClick = {
                                        onBorrarLibro(libro)
                                    }
                                ) {
                                    Icon(
                                        Icons.Default.Delete,
                                        contentDescription = "Borrar libro",
                                        tint = MaterialTheme.colorScheme.error
                                    )
                                }
                            } else {
                                Icon(
                                    Icons.Default.ChevronRight,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                    }
                }
            }
        }
    }

}

@Preview(
    showBackground = true,
    device = "id:pixel_7"
)
@Composable
fun ListaLibrosPreview() {

    BibliotecaTheme {
        ListaLibros(
            nombrePersona = "Juan Pérez",
            libroSeleccionado =
                rememberSaveable { mutableIntStateOf(2) },
            libros = listOf(
                Libro(1, "El Quijote", "Miguel de Cervantes", true, "Novela"),
                Libro(2, "Cien años de soledad", "Gabriel García Márquez", false, "Novela"),
                Libro(3, "La sombra del viento", "Carlos Ruiz Zafón", true, "Novela"),
            ),
            onCambiarLeido = {},
            onBorrarLibro = {},
            modifier = Modifier
        )
    }

}