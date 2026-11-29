package com.example.examen1eva.ui.common

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.examen1eva.domain.modelo.Libro
import com.example.examen1eva.ui.theme.BibliotecaTheme
import com.example.examen1eva.ui.theme.Outline
import com.example.examen1eva.ui.theme.PurpleLight

@Composable
fun FormularioLibro(

    libro: Libro,
    enableAñadir: Boolean,
    onChangeLibro: (Libro) -> Unit,
    onAddLibro: (Libro) -> Unit,
    modifier: Modifier = Modifier

) {


    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 8.dp),
        colors = CardDefaults.cardColors(
            containerColor = PurpleLight
        ),
        border = BorderStroke(1.dp, Outline),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(
            modifier = Modifier.padding(10.dp)
        ) {
            Text(
                "＋ Añadir libro",
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(Modifier.height(6.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                CampoCompacto(
                    value = libro.titulo,
                    onValueChange = { onChangeLibro(libro.copy(titulo = it)) },
                    placeholder = "Título",
                    modifier = Modifier.weight(1f)
                )
                CampoCompacto(
                    value = libro.autor,
                    onValueChange = { onChangeLibro(libro.copy(autor = it)) },
                    placeholder = "Autor",
                    modifier = Modifier.weight(1f)
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 0.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    modifier = Modifier.toggleable(
                        value = libro.leido,
                        onValueChange = { onChangeLibro(libro.copy(leido = it)) },
                        role = Role.Checkbox
                    ),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = libro.leido,
                        onCheckedChange = null,
                        modifier = Modifier.scale(0.8f)
                            .background(
                            color = MaterialTheme.colorScheme.background,

                            ),
                    )
                    Text("¿Leído?", fontSize = 12.sp)
                }

                Text("Género", fontSize = 12.sp, fontWeight = FontWeight.Bold)

                listOf("Fantasía", "Ciencia ficción", "Aventura").forEach { opcion ->
                    Row(
                        modifier = Modifier.selectable(
                            selected = libro.genero == opcion,
                            onClick = { onChangeLibro(libro.copy(genero = opcion)) },
                            role = Role.RadioButton
                        ),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = libro.genero == opcion,
                            onClick = null,
                            modifier = Modifier.scale(0.8f).background(
                                color = MaterialTheme.colorScheme.background,
                                shape = RoundedCornerShape(50)
                            ),

                        )
                        Text(
                            opcion, fontSize = 10.sp, maxLines = 1,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }
                }
            }
            Button(
                onClick = { onAddLibro(libro) },
                enabled = enableAñadir,
                modifier = Modifier.align(Alignment.End),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Icon(
                    Icons.Default.Add,
                    contentDescription = null
                )
                Text("Añadir libro")
            }
        }

    }


}


@Preview(
    showBackground = true,
    device = "spec:width=411dp,height=891dp,orientation=portrait",
    showSystemUi = true
)
@Composable
fun FormularioLibroPreview() {
    BibliotecaTheme {
        FormularioLibro(
            libro = Libro(
                id = 0,
                titulo = "titulo",
                autor = "autor",
                leido = false,
                genero = "genero"
            ),
            onChangeLibro = {},
            enableAñadir = true,
            onAddLibro = {}
        )
    }
}