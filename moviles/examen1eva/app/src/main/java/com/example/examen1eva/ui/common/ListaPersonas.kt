package com.example.examen1eva.ui.common

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.LibraryBooks
import androidx.compose.material.icons.filled.AcUnit
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.outlined.SupervisorAccount
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.examen1eva.domain.modelo.Persona
import com.example.examen1eva.ui.theme.Outline
import com.example.examen1eva.ui.theme.PurpleLight


@Composable
fun ListaPersonas(
    personas: List<Persona>,
    personaSeleccionada:Persona? = null,
    onBorrarPersona: (Int) -> Unit,
    onChangePersonaSeleccionada: (Persona) -> Unit,

    modifier: Modifier = Modifier) {

    Column(modifier= modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                Icons.Outlined.SupervisorAccount,
                contentDescription = null,
                modifier = Modifier.size(30.dp),
                tint = MaterialTheme.colorScheme.primary
            )
            Text(
                "Personas",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.weight(1f).padding(start = 8.dp),
                color = MaterialTheme.colorScheme.primary
            )

            if (personaSeleccionada != null) {
                Button(
                    onClick = {
                        onBorrarPersona(personaSeleccionada.id)
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error
                    ),
                    contentPadding = PaddingValues(
                        horizontal = 10.dp
                    ),
                    modifier = Modifier.height(32.dp)
                ) {
                    Icon(
                        Icons.Default.Delete,
                        contentDescription = null
                    )
                    Spacer(Modifier.width(4.dp))
                    Text("Borrar persona", fontSize = 10.sp, lineHeight = 12.sp)
                }
            }
        }

        Spacer(Modifier.height(6.dp))

        // LISTA HORIZONTAL DE PERSONAS

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.heightIn(max = 112.dp)
        ) {
            items(items = personas, key = { it.id }) { p ->

                val seleccionada = p == personaSeleccionada

                Card(
                    modifier = Modifier
                        .width(112.dp)
                        .fillMaxHeight()
                        .clickable {
                            onChangePersonaSeleccionada(p)
                        },
                    colors = CardDefaults.cardColors(
                        containerColor =
                            if (seleccionada) PurpleLight
                            else Color.White
                    ),
                    border = if (seleccionada)
                        BorderStroke(2.dp, MaterialTheme.colorScheme.primary)
                    else BorderStroke(1.dp, Outline)
                ) {
                    Box(Modifier.fillMaxSize()) {

                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(5.dp),
                            horizontalAlignment =
                                Alignment.CenterHorizontally,
                            verticalArrangement =
                                Arrangement.Center
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(42.dp)
                                    .background(
                                        color = MaterialTheme.colorScheme.secondary,
                                        RoundedCornerShape(50)
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    p.nombre.take(2).uppercase(),
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            Spacer(Modifier.height(4.dp))

                            Text(
                                p.nombre,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )

                            Text(
                                "${p.libros.size} libros",
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }

                        if (p.libros.size > 3) {
                            Icon(
                                Icons.AutoMirrored.Filled.LibraryBooks,
                                contentDescription = "Más de tres libros",
                                tint = Color(0xFFD98B20),
                                modifier = Modifier
                                    .align(Alignment.TopEnd)
                                    .padding(4.dp)
                                    .size(19.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}


@Preview(showBackground = true,
    device = "id:pixel_7_pro",)
@Composable
fun ListaPersonasPreview() {
    ListaPersonas(
        personas = listOf(
            Persona(
                id = 1,
                nombre = "Juan",
                libros = emptyList(),

            ),
            Persona(
                id = 2,
                nombre = "Pedro",
                libros = emptyList(),

            ),
            Persona(
                id = 3,
                nombre = "Maria",
                libros = emptyList(),
            ),
        ),
        personaSeleccionada = Persona(id = 2, nombre = "Pedro", libros = emptyList()),
        onChangePersonaSeleccionada = {},
        onBorrarPersona = {}
    )
}