package org.dermalyzer.core.presentation.util

import dermalyzer.core.presentation.generated.resources.Res
import dermalyzer.core.presentation.generated.resources.error_bad_request
import dermalyzer.core.presentation.generated.resources.error_conflict
import dermalyzer.core.presentation.generated.resources.error_disk_full
import dermalyzer.core.presentation.generated.resources.error_forbidden
import dermalyzer.core.presentation.generated.resources.error_no_internet
import dermalyzer.core.presentation.generated.resources.error_not_found
import dermalyzer.core.presentation.generated.resources.error_payload_too_large
import dermalyzer.core.presentation.generated.resources.error_request_timeout
import dermalyzer.core.presentation.generated.resources.error_serialization
import dermalyzer.core.presentation.generated.resources.error_server
import dermalyzer.core.presentation.generated.resources.error_service_unavailable
import dermalyzer.core.presentation.generated.resources.error_too_many_requests
import dermalyzer.core.presentation.generated.resources.error_unauthorized
import dermalyzer.core.presentation.generated.resources.error_unknown
import org.dermalyzer.core.domain.util.DataError

fun DataError.toUiText(): UiText {
    val stringRes = when (this) {
        DataError.Remote.BAD_REQUEST -> Res.string.error_bad_request
        DataError.Remote.REQUEST_TIMEOUT -> Res.string.error_request_timeout
        DataError.Remote.UNAUTHORIZED -> Res.string.error_unauthorized
        DataError.Remote.FORBIDDEN -> Res.string.error_forbidden
        DataError.Remote.NOT_FOUND -> Res.string.error_not_found
        DataError.Remote.CONFLICT -> Res.string.error_conflict
        DataError.Remote.TOO_MANY_REQUESTS -> Res.string.error_too_many_requests
        DataError.Remote.NO_INTERNET -> Res.string.error_no_internet
        DataError.Remote.PAYLOAD_TOO_LARGE -> Res.string.error_payload_too_large
        DataError.Remote.SERVER_ERROR -> Res.string.error_server
        DataError.Remote.SERVICE_UNAVAILABLE -> Res.string.error_service_unavailable
        DataError.Remote.SERIALIZATION_ERROR -> Res.string.error_serialization
        DataError.Remote.UNKNOWN -> Res.string.error_unknown
        DataError.Local.DISK_FULL -> Res.string.error_disk_full
        DataError.Local.NOT_FOUND -> Res.string.error_not_found
        DataError.Local.UNKNOWN -> Res.string.error_unknown
    }
    return UiText.StringResourceText(stringRes)
}
