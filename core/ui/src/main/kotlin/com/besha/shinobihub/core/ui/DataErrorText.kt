package com.besha.shinobihub.core.ui

import androidx.annotation.StringRes
import com.besha.shinobihub.core.domain.util.DataError

/** The message to show the user for an error. */
@StringRes
fun DataError.toStringRes(): Int =
    when (this) {
        DataError.Network.NO_INTERNET -> R.string.error_no_internet
        DataError.Network.REQUEST_TIMEOUT -> R.string.error_request_timeout
        DataError.Network.UNAUTHORIZED -> R.string.error_unauthorized
        DataError.Network.NOT_FOUND -> R.string.error_not_found
        DataError.Network.TOO_MANY_REQUESTS -> R.string.error_too_many_requests
        DataError.Network.SERVER -> R.string.error_server
        DataError.Network.SERIALIZATION -> R.string.error_serialization
        DataError.Network.UNKNOWN -> R.string.error_unknown
        DataError.Local.NOT_LOGGED_IN -> R.string.error_not_logged_in
        DataError.Local.UNSUPPORTED_MEDIA_TYPE -> R.string.error_unsupported_media_type
    }
