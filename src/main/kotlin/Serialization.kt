package com.dam2

import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.application.*
import io.ktor.server.plugins.contentnegotiation.*
import kotlinx.serialization.json.Json

fun Application.configureSerialization() {
    install(ContentNegotiation) {
        json(Json {
            prettyPrint = true // Hace que el JSON se vea ordenado
            isLenient = true
            ignoreUnknownKeys = true
        })
    }
}