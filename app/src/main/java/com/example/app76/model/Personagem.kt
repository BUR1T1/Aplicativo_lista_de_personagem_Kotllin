package com.example.app.model

data class Personagem(
    val nome: String,
    val especie: String,
    val classe: String,
    val nivel: Int
)

val personagensExemplo = listOf(
    Personagem("sukuna", "demonio", "especial", 12),
    Personagem("luffy", "humano", "pirata", 11),
    Personagem("naruto", "Humano", "ninja", 15),
    Personagem("Tangiro", "humano", "samurai", 20)
)
