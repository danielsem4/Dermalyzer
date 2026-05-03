package org.dermalyzer.core.data.networking

import io.ktor.client.call.body
import io.ktor.client.statement.HttpResponse
import io.ktor.util.network.UnresolvedAddressException
import kotlinx.serialization.SerializationException
import org.dermalyzer.core.domain.util.DataError
import org.dermalyzer.core.domain.util.Result

suspend inline fun <reified T> safeApiCall(
    block: () -> HttpResponse,
): Result<T, DataError> {
    val response = try {
        block()
    } catch (_: UnresolvedAddressException) {
        return Result.Failure(DataError.Remote.NO_INTERNET)
    } catch (_: SerializationException) {
        return Result.Failure(DataError.Remote.SERIALIZATION_ERROR)
    } catch (_: Exception) {
        return Result.Failure(DataError.Remote.UNKNOWN)
    }

    return when (response.status.value) {
        in 200..299 -> Result.Success(response.body<T>())
        400 -> Result.Failure(DataError.Remote.BAD_REQUEST)
        401 -> Result.Failure(DataError.Remote.UNAUTHORIZED)
        403 -> Result.Failure(DataError.Remote.FORBIDDEN)
        404 -> Result.Failure(DataError.Remote.NOT_FOUND)
        409 -> Result.Failure(DataError.Remote.CONFLICT)
        413 -> Result.Failure(DataError.Remote.PAYLOAD_TOO_LARGE)
        429 -> Result.Failure(DataError.Remote.TOO_MANY_REQUESTS)
        in 500..599 -> Result.Failure(DataError.Remote.SERVER_ERROR)
        else -> Result.Failure(DataError.Remote.UNKNOWN)
    }
}
