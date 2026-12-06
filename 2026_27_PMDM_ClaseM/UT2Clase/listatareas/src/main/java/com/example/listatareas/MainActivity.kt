package com.example.listatareas

import android.graphics.drawable.Icon
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.traceEventEnd
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.listatareas.ui.theme.ProyectoUT2ClaseTheme
import kotlin.collections.mutableListOf

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PantallaTareas()
        }
    }

    data class Tarea(
        val id: Int,
        val titulo: String,
        val hecha: Boolean = false
    )

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    private fun PantallaTareas() {
        val textos = listOf("Estudiar A", "Comprar B", "Arreglar C", "Recoger D")
        val tareas = remember {
            mutableStateListOf(
                Tarea(1, "Estudiar A"),
                Tarea(2, "Comprar B"),
                Tarea(3, "Arreglar C"),
                Tarea(4, "Recoger D"),

                )
        }

        var mostrarAnadir by remember { mutableStateOf(false) }

        //Para el dialogo
        var textoTarea by remember { mutableStateOf("") }
        var siguienteId by remember { mutableIntStateOf(5) }

        ProyectoUT2ClaseTheme {
            Scaffold(
                modifier = Modifier.fillMaxSize(),
                topBar = { TopAppBar(title = { Text("Lista de tareas") }) },
                floatingActionButton = {
                    FloatingActionButton(
                        onClick = { mostrarAnadir = true }
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.ic_add),
                            contentDescription = "Añadir tarea"
                        )
                    }
                }

            ) { innerPadding ->
                LazyColumn(
                    modifier = Modifier.padding(innerPadding),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(tareas, key = { it.id }) { tarea ->
                        FilaTarea(tarea)
                    }
                }
            }//Fin del Scafold
            if (mostrarAnadir) {
                AlertDialog(
                    onDismissRequest = {
                        mostrarAnadir = false
//                        textoTarea = ""  // activando esta linea se elimina el texto cuando se cierra la ventana sin añadir.
                    },
                    title = { Text("Nueva tarea:") },
                    text = {
                        OutlinedTextField(
                            value = textoTarea,
                            onValueChange = { textoTarea = it },
                            label = { Text("Descripcion de la tarea") },
                            singleLine = true
                        )
                    },
                    confirmButton = {
                        TextButton(
                            onClick = {
                                tareas.add(Tarea(siguienteId, textoTarea.trim()))
                                siguienteId++
                                mostrarAnadir = false
                            }
                        ) {
                            Text("Añadir")
                        }
                    },
                    dismissButton = {}
                )
            }
        }

    }


    @Composable
    fun FilaTarea(tarea: Tarea) {
        Card(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = tarea.titulo,
                modifier = Modifier.padding(16.dp)
            )
        }
    }

    @Preview(showBackground = true, showSystemUi = true)
    @Composable
    fun GreetingPreview() {
        PantallaTareas()
    }

}