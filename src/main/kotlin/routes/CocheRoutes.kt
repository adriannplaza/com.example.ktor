package com.dam2.routes

import com.dam2.module.Coche
import com.dam2.module.GestionCoches
import io.ktor.http.HttpStatusCode
import io.ktor.server.application.call
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.response.respondText
import io.ktor.server.routing.Route
import io.ktor.server.routing.delete
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import io.ktor.server.routing.route

fun Route.cochesRouting() {
    route("/coches") {
        get {
            call.respond(GestionCoches.getCoches())
        }

        get("/{id}") {
            val id = call.parameters["id"]?.toIntOrNull()
            if (id == null) {
                call.respondText("El ID debe ser un número.", status = HttpStatusCode.BadRequest)
                return@get
            }
            val coche = GestionCoches.getCocheByID(id)
            if (coche != null) {
                call.respond(coche)
            } else {
                call.respondText("No se ha encontrado ningún coche con el id $id.", status = HttpStatusCode.NotFound)
            }
        }

        post {
            try {
                val coche = call.receive<Coche>()
                val newCoche = GestionCoches.addCoche(coche)
                call.respond(newCoche)
            } catch (e: Exception) {
                call.respondText("JSON con formato no válido.", status = HttpStatusCode.BadRequest)
            }
        }

        delete("/{id}") {
            val id = call.parameters["id"]?.toIntOrNull()
            if (id == null) {
                call.respondText("El ID debe ser un número.", status = HttpStatusCode.BadRequest)
                return@delete
            }

            if (GestionCoches.deleteCoche(id)) {
                call.respondText("Coche con id $id eliminado.", status = HttpStatusCode.OK)
            } else {
                call.respondText("No se ha encontrado ningún coche con el id $id.", status = HttpStatusCode.NotFound)
            }
        }
    }
}
