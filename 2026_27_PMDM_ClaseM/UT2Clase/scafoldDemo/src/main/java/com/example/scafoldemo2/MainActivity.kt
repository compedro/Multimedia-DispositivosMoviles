package com.example.scafoldemo2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.focusGroup
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.BottomAppBarDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.scafoldemo2.ui.theme.ProyectoUT2ClaseTheme
import androidx.compose.material3.*
import androidx.compose.material3.CheckboxDefaults.colors
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextDecoration

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProyectoUT2ClaseTheme {
                MyScaffold()
            }
        } // Fin del theme
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GreetingPreview() {
    ProyectoUT2ClaseTheme {
        MyScaffold()
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MyScaffold() {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(title = {
                Text(
                    text = "Texto de TopBar",
                    Modifier.padding(16.dp),
                    color = Color.White
                )
            }, colors = TopAppBarDefaults.topAppBarColors(Color.Magenta))
        },// fin llave deL topbar


        floatingActionButton = {
            FloatingActionButton(
                onClick = { println("funciona!!!") }  // tarea a realizar dentro de las llaves
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_add),
                    contentDescription = "Añadir"
                )
            }
        },
        bottomBar = {
            BottomAppBar(contentColor = Color.Magenta, containerColor = Color.LightGray) {
                Text(
                    text = "Final de la app",
                    Modifier.padding(16.dp)
                )
            }
        }
    ) { innerPadding -> // cierre parentesis de Scaffold

        Column(Modifier.padding(16.dp).background(Color.Yellow).fillMaxWidth().fillMaxSize()) {
            Text(
                text = "Contenido de la panatalla",
                modifier = Modifier.padding(innerPadding).background(Color.Green),
                color = Color.Red,
            )
            Text(
                text = "Contenido de la panatalla2",
                modifier = Modifier.padding(innerPadding).background(Color(255,128,0)),
                color = Color.Blue,
                textDecoration = TextDecoration.Underline,

            )
        }
    }
}