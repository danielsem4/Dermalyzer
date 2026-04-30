package org.dermalyzer.auth.routes

import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.auth.*
import io.ktor.server.auth.jwt.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import org.dermalyzer.auth.domain.model.UserRole
import org.dermalyzer.plugins.ErrorResponse

class RoleAuthorizationConfig {
    var roles: Set<UserRole> = emptySet()
}

val RoleAuthorizationPlugin = createRouteScopedPlugin(
    name = "RoleAuthorization",
    createConfiguration = ::RoleAuthorizationConfig,
) {
    on(AuthenticationChecked) { call ->
        val principal = call.principal<JWTPrincipal>()
        val userRole = principal?.payload?.getClaim("role")?.asString()
            ?.let { runCatching { UserRole.valueOf(it) }.getOrNull() }

        if (userRole == null || userRole !in pluginConfig.roles) {
            call.respond(HttpStatusCode.Forbidden, ErrorResponse("Insufficient permissions"))
        }
    }
}

fun Route.authorize(vararg roles: UserRole, build: Route.() -> Unit) {
    install(RoleAuthorizationPlugin) { this.roles = roles.toSet() }
    build()
}
