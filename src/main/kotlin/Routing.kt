package com.dam2

import com.dam2.routes.cochesRouting
import io.ktor.server.application.Application
import io.ktor.server.application.call
import io.ktor.server.http.content.staticResources
import io.ktor.server.response.respondText
import io.ktor.server.routing.get
import io.ktor.server.routing.routing

fun Application.configureRouting() {
    routing {
        get("/") {
            call.respondText("API maxima super muy grande de Coches")
        }

        cochesRouting()


        staticResources("/static", "static")
    }
}
