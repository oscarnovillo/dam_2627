package com.example.micomposito.ui.main

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfoV2

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.window.core.layout.WindowSizeClass
import coil.compose.AsyncImage
import com.example.micomposito.R
import com.example.micomposito.domain.model.Pirata
import com.example.micomposito.ui.common.DeviceConfiguration
import com.example.micomposito.ui.common.currentDeviceConfiguration
import com.example.micomposito.ui.theme.Dimens
import com.example.micomposito.ui.theme.MiCompositoTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent   {
            MiCompositoTheme {

                MainPantalla()
            }
        }
    }
}


@SuppressLint("CoroutineCreationDuringComposition")
@Composable
fun MainPantalla(modifier: Modifier = Modifier,
                 viewModel : MainViewModel = hiltViewModel(),
                 windowSizeClass: WindowSizeClass = currentWindowAdaptiveInfoV2().windowSizeClass
) {


    val state by viewModel.state.collectAsStateWithLifecycle()

    val snackbarHostState = remember() { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    LaunchedEffect(state.error) {
        state.error?.let { error ->
            scope.launch {
                snackbarHostState.showSnackbar(error)
            }
            viewModel.limpiarError()
        }
    }

    Responsivisismo(
        state = state,
        snackbarHostState = snackbarHostState,
        onChangePirata = viewModel::onChangePirata, onAddPirata = viewModel::onAddPirata,
        modifier = modifier,
        onBorrarPirata = viewModel::onBorrarPirata,
        onShowError = {
            scope.launch {
                snackbarHostState.showSnackbar(it)
            }
        },
    )


}

@Composable
fun Responsivisismo(
    modifier: Modifier = Modifier,
    state: MainState,
    snackbarHostState : SnackbarHostState,
    onChangePirata: (Pirata) -> Unit,
    onAddPirata: () -> Unit,
    onBorrarPirata : (Pirata) -> Unit,
    onShowError : (String) -> Unit,

   ) {

    when (currentDeviceConfiguration()) {
        DeviceConfiguration.MOBILE_PORTRAIT -> {
            MainPantallaContentPortrait(
                state = state,
                snackbarHostState = snackbarHostState,
                onChangePirata = onChangePirata,
                onAddPirata = onAddPirata,
                modifier = modifier,
                onBorrarPirata = onBorrarPirata,
                onShowError = onShowError,
            )
        }
        DeviceConfiguration.MOBILE_LANDSCAPE -> {
            MainPantallaContentLandscape(
                state = state,
                snackbarHostState = snackbarHostState,
                onChangePirata = onChangePirata,
                onAddPirata = onAddPirata,
                modifier = modifier,
                onBorrarPirata = onBorrarPirata,
                onShowError = onShowError,
            )
        }
        DeviceConfiguration.TABLET_PORTRAIT,
        DeviceConfiguration.TABLET_LANDSCAPE,
        DeviceConfiguration.DESKTOP -> {
            // Diseño expandido de varias columnas
        }
    }
    
}

@Composable
fun MainPantallaContentLandscape(
    modifier: Modifier = Modifier,
    state: MainState,
    snackbarHostState : SnackbarHostState,
    onChangePirata: (Pirata) -> Unit,
    onAddPirata: () -> Unit,
    onBorrarPirata : (Pirata) -> Unit,
    onShowError : (String) -> Unit,

    ) {



    Scaffold(
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState)
        },


        modifier = Modifier.fillMaxSize()) { innerPadding ->

        Column {

            Column(modifier = Modifier.padding(innerPadding)) {
                Cabecera(
                    state = state,
                    onAddPirata = onAddPirata,
                    onChangePirata = onChangePirata,
                    modifier = Modifier.weight(0.15F)
                )
                ListadoPiratas(state, onBorrarPirata)

                FilaDeMierda(
                    colorTexto = Color.Yellow,
                    modifier = Modifier
                        .weight(0.2F)
                        .background(Color.Black)
                )

            }
        }
    }


}

@Composable
fun MainPantallaContentPortrait(
    modifier: Modifier = Modifier,
    state: MainState,
    snackbarHostState : SnackbarHostState,
    onChangePirata: (Pirata) -> Unit,
    onAddPirata: () -> Unit,
    onBorrarPirata : (Pirata) -> Unit,
    onShowError : (String) -> Unit,

    ) {



    Scaffold(
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState)
        },


        modifier = Modifier.fillMaxSize()) { innerPadding ->

        Column {
            Cabecera(
                state = state,
                onAddPirata = onAddPirata,
                onChangePirata = onChangePirata,
                onSacarSnackbar = { texto ->
                   onShowError(texto)
                }
            ) {
                // Imagen del personaje
                AsyncImage(
                    model ="https://picsum.photos/200" ,
                    contentDescription = "name",
                    modifier = Modifier
                        .size(Dimens.minButtonWidth)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.surfaceVariant),
                    contentScale = ContentScale.Fit
                )
                Text(stringResource(R.string.hola))
            }
            Column(modifier = Modifier.padding(innerPadding)) {
                Cabecera(
                    state = state,
                    onAddPirata = onAddPirata,
                    onChangePirata = onChangePirata,
                    modifier = Modifier.weight(0.15F)
                )
                ListadoPiratas(state, onBorrarPirata)

                FilaDeMierda(
                    colorTexto = Color.Yellow,
                    modifier = Modifier
                        .weight(0.2F)
                        .background(Color.Black)
                )

            }
        }
    }


}



@Composable
private fun Cabecera(
    state: MainState,
    onAddPirata: () -> Unit,
    onChangePirata: (Pirata) -> Unit,
    onSacarSnackbar: (String) -> Unit = {},
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit = {},
) {
    Row(modifier = modifier) {
        Column (modifier = Modifier.weight(0.3F)){
            content()
            val stateTexto = TextFieldState(state.texto)
            ElevatedButton(onClick = {
                onSacarSnackbar("texto")
                onAddPirata()
            }) {

                Text("Add")
                OutlinedTextField(
                    value = state.pirata.nombre,
                    onValueChange = { texto: String -> onChangePirata(state.pirata.copy(nombre = texto)) },
                )
            }
        }
        if (state.loading) {
            CircularProgressIndicator()
        }

        Column() {
            OutlinedTextField(
                value = state.pirata.nombre,
                onValueChange = { texto: String -> onChangePirata(state.pirata.copy(nombre = texto)) },
            )
            OutlinedTextField(
                state = state.textStatePirata,

                )
        }


    }

}

@Composable
private fun ColumnScope.ListadoPiratas(
    state: MainState,
    onBorrarPirata: (Pirata) -> Unit
) {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(1.dp),
        modifier = Modifier
            .weight(0.65F)
            .background(Color.Blue)
            .fillMaxWidth()
    ) {
        items(
            items = state.piratas,
            key = { pirata -> pirata.nombre } // clave estable: evita recomposiciones innecesarias
        ) { pirata ->
            ItemPirata(pirata, onBorrarPirata)

        }
    }
}

@Composable
fun ItemPirata(
    pirata: Pirata,
    onBorrar: (Pirata) -> Unit
) {
    Card(modifier= Modifier.fillMaxSize()
        ){
        Text( pirata.nombre ,
            modifier = Modifier.clickable{
                onBorrar(pirata)
            }
            )
    }
}

@Composable
fun FilaDeMierda(text : String = "Android",colorTexto : Color,modifier: Modifier = Modifier) {
    Column(modifier = modifier){
    (1..3).forEach {
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(5F)
        )
        {
            Greeting(
                name = text,
                modifier = modifier
                    .background(colorTexto, CircleShape)



            )
            Box(modifier = Modifier
                .background(MaterialTheme.colorScheme.error)
                .weight(0.8F)) {
                Greeting(
                    name = "TuPutaMadre",
                    modifier = Modifier.align(Alignment.BottomCenter)

                )
                Greeting(
                    name = "TuPutaMadre2, el regreo",

                    )
            }
        }
    }
    }
    
}
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        style= MaterialTheme.typography.bodyMedium,
        modifier = modifier
    )
}



@Preview(showBackground = true, device = "spec:parent=medium_phone,orientation=portrait",
    showSystemUi = true, name = "not loading"
)
@Preview(showBackground = true, device = "spec:parent=medium_phone,orientation=landscape",
    showSystemUi = true, name ="landscape"
)
@Composable
fun GreetingPreviewNotLoading() {
    MiCompositoTheme {
        Responsivisismo(
            state = MainState(
                texto = "uno",
                loading = false,
                textStatePirata = TextFieldState("mierda"),
                pirata = Pirata("Nami", "")
            ),

            onChangePirata = { },
            onBorrarPirata = {},

            onAddPirata = { },
            onShowError = {},

            snackbarHostState = SnackbarHostState(),
        )
    }

}
