package com.example.practica2

import android.R.attr.onClick
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.practica2.ui.theme.Practica2Theme
import org.intellij.lang.annotations.JdkConstants

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Practica2Theme {
            tablero()
            }
        }
    }
}


@Preview
@Composable
fun tablero(puntajeViewModel :PuntajeViewModel = viewModel()){
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally) {

        //titulo
        Text(text = "Marcador del partido", fontSize = 30.sp, modifier = Modifier.padding(20.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ){

            //primer equipo soles de mexicali
            equipoInfo(
                nombre = "Soles de Mexicali",
                puntos = puntajeViewModel.puntosSoles,
                alIncrementarPuntos = {puntos -> puntajeViewModel.agregarPuntosSoles(puntos)}
            )

            //info segundo equipo diablos rojos
            equipoInfo(
                nombre = "Diablos Rojos",
                puntos = puntajeViewModel.puntosDiablos,
                alIncrementarPuntos = {puntos -> puntajeViewModel.agregarPuntosDiablos(puntos)}
            )

        }

        //espacio entre los botones de puntos y el de resetear
        Spacer(modifier = Modifier.height(15.dp))

        //boton de resetear puntaje
        Button(onClick = {puntajeViewModel.resetearPuntos()}) {
            Text(text = "Resetear puntaje")
        }
    }
}

@Composable
fun equipoInfo(nombre :String, puntos: Int, alIncrementarPuntos: (Int) -> Unit){
    Column(horizontalAlignment = Alignment.CenterHorizontally){
        Text(text = nombre, fontSize = 20.sp)
        Text(text = "$puntos", fontSize = 60.sp)

        Button(onClick = {alIncrementarPuntos(1)}){
            Text(text = "+1 Punto")
        }

        Button(onClick = {alIncrementarPuntos(2)}) {
            Text(text = "+2 Puntos")
        }

        Button(onClick = {alIncrementarPuntos(3)}){
            Text(text = "+3 Puntos")
        }
    }
}
