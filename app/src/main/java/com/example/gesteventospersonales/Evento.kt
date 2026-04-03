package com.example.gesteventospersonales

import java.io.Serializable

data class Evento(
    val nombre: String,
    val lugar: String,
    val fecha: String,
    val hora: String,
    val tipo: String
) : Serializable