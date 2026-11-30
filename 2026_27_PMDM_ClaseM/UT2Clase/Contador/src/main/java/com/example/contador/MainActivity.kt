package com.example.contador

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.contador.ui.theme.ProyectoUT2ClaseTheme
import org.w3c.dom.Text

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        Log.d("Contador","onCreate")
        setContent {
            ProyectoUT2ClaseTheme {
                Contador()
                }
            }
        }

    override fun onStart() {
        super.onStart()
        Log.d("Contador","onStart")
    }
    override fun onResume() {
        super.onResume()
        Log.d("Contador","onResume")
    }
    override fun onPause() {
        super.onPause()
        Log.d("Contador","onPause")
    }
    override fun onStop() {
        super.onStop()
        Log.d("Contador","onStop")
    }
    override fun onRestart() {
        super.onRestart()
        Log.d("Contador","onRestart")
    }
    override fun onDestroy() {
        super.onDestroy()
        Log.d("Contador","onDestroy")
    }

    }


@Composable
fun Contador(modifier: Modifier= Modifier) {
    Log.d("Contador","Contador se ejecuta")  // Sirve para ver en el log el proceso  y el mensaje asociado
    var contador by rememberSaveable { mutableStateOf(0) }
    var pulsaciones by rememberSaveable { mutableIntStateOf(0) }
    val colorNumero = if (contador<0) {
        MaterialTheme.colorScheme.error
    } else {
        MaterialTheme.colorScheme.onBackground
    }
    ProyectoUT2ClaseTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innePadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innePadding)
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)

            ) {
                Text(
                    text = "Contador de Pedro",
                    fontSize = 24.sp
                )
                Text(
                    text = "$contador",
                    fontSize = 48.sp,
//                    color = if (contador<0) Color.Red else Color.Unspecified
                    color= colorNumero
                    
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = {
                            contador--
                            pulsaciones++
                        }
                    ) {
                        Text("Restar")
                    }
                    Button(
                        onClick = {
                            contador++
                            pulsaciones++
                        }
                    ) {
                        Text("Sumar")
                    }
                }
                OutlinedButton(
                    onClick = {
                        contador =0
                        pulsaciones=0
                    }
                ) {
                    Text("Reiniciar")
                }
                Text("Pulsaciones de Pedro: $pulsaciones")

            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ContadorPreview() {
    ProyectoUT2ClaseTheme {
        Contador()
    }
}