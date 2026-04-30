package org.dermalyzer.plugins

import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import org.dermalyzer.auth.routes.authRoutes

fun Application.configureRouting() {
    routing {
        get("/") {
            call.respondText("Dermalyzer API is running")
        }

        route("/api/v1") {
            authRoutes()
        }
    }
}
