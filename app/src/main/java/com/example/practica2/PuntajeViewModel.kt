package com.example.practica2

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class PuntajeViewModel : ViewModel(){

    var puntosSoles by mutableStateOf(0)
    var puntosDiablos by mutableStateOf(0)

    fun agregarPuntosSoles(puntos :Int){
        puntosSoles += puntos
    }

    fun agregarPuntosDiablos(puntos :Int){
        puntosDiablos += puntos
    }

    fun resetearPuntos(){
        puntosSoles = 0
        puntosDiablos = 0
    }
}