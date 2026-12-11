package com.besha.shinobihub.core.domain.util

/** Why a data call failed. The UI turns each case into a message; nothing above the data layer sees exceptions. */
sealed interface DataError {
    /** A TMDB request failed. */
    enum class Network : DataError {
        NO_INTERNET,
        REQUEST_TIMEOUT,

        /** 401: the session is missing or expired, or the login was rejected. */
        UNAUTHORIZED,
        NOT_FOUND,
        TOO_MANY_REQUESTS,
        SERVER,

        /** The response could not be read into the expected shape. */
        SERIALIZATION,
        UNKNOWN,
    }

    /** The call was refused before reaching the network. */
    enum class Local : DataError {
        NOT_LOGGED_IN,

        /** The operation does not exist for that media type, e.g. reviews of a person. */
        UNSUPPORTED_MEDIA_TYPE,
    }
}
