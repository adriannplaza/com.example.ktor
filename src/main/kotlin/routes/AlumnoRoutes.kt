package com.dam2.routes

import com.dam2.module.Alumno
import com.dam2.module.GestionAlumnos
import io.ktor.http.HttpStatusCode
import io.ktor.serialization.JsonConvertException
import io.ktor.server.application.call
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.response.respondText
import io.ktor.server.routing.Route
import io.ktor.server.routing.delete
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import io.ktor.server.routing.route

fun Route.alumnosRouting() {
    route("/alumnos") {
        get {
            call.respond(GestionAlumnos.getAlumnos())
        }
        get("/{id}") {
            val id = call.parameters["id"]
            val alumno = GestionAlumnos.getAlumnoByID(id?.toInt() ?: 0)
            if (alumno != null) {
                call.respond(alumno)
            } else {
                call.respondText("No existes ningun alumno con el id = $id")
            }
        }
        post {
            try {
                val alumno = call.receive<Alumno>()
                GestionAlumnos.addAlumno(alumno)
                call.respondText("Alumno almacenado correctamente", status = HttpStatusCode.Created)
            } catch (jce: JsonConvertException) {
                call.respondText(
                    text = "El Json no es correcto, ${jce.message}",
                    status = HttpStatusCode.BadRequest
                )
            } catch (iae: IllegalArgumentException) {
                call.respondText(text = iae.message!!, status = HttpStatusCode.BadRequest)
            }
        }
        delete {
            try {
                val idAlumno = call.receive<Int>()
                if (GestionAlumnos.deleteAlumno(idAlumno)) {
                    call.respondText("Alumno con id = $idAlumno borrado correctamente", status = HttpStatusCode.OK)
                } else {
                    call.respondText("No existe ningun alumno con el id = $idAlumno",
                        status = HttpStatusCode.NotFound)
                }
            } catch (e: Exception) {
                call.respondText(
                    "Debe pasar un id válido como parámetro en el body",
                    status = HttpStatusCode.BadRequest
                )
            }
        }
    }
}

private fun GestionAlumnos.deleteAlumno(idAlumno: Int): Boolean {
    return TODO("Provide the return value")
}
