package com.besha.shinobihub.core.data.network

import com.besha.shinobihub.core.domain.util.DataError
import com.besha.shinobihub.core.domain.util.DataResult
import java.io.IOException
import java.net.SocketTimeoutException
import kotlin.coroutines.cancellation.CancellationException
import kotlinx.serialization.SerializationException
import retrofit2.Response

/** Runs a Retrofit call and turns HTTP codes and exceptions into a typed [DataError]. */
internal suspend fun <T> safeApiCall(call: suspend () -> Response<T>): DataResult<T> {
    val response =
        try {
            call()
        } catch (e: CancellationException) {
            throw e
        } catch (e: SocketTimeoutException) {
            return DataResult.Error(DataError.Network.REQUEST_TIMEOUT)
        } catch (e: IOException) {
            return DataResult.Error(DataError.Network.NO_INTERNET)
        } catch (e: SerializationException) {
            return DataResult.Error(DataError.Network.SERIALIZATION)
        } catch (e: Exception) {
            return DataResult.Error(DataError.Network.UNKNOWN)
        }

    if (!response.isSuccessful) return DataResult.Error(httpError(response.code()))
    val body = response.body() ?: return DataResult.Error(DataError.Network.SERIALIZATION)
    return DataResult.Success(body)
}

private fun httpError(code: Int): DataError.Network =
    when (code) {
        401 -> DataError.Network.UNAUTHORIZED
        404 -> DataError.Network.NOT_FOUND
        408 -> DataError.Network.REQUEST_TIMEOUT
        429 -> DataError.Network.TOO_MANY_REQUESTS
        in 500..599 -> DataError.Network.SERVER
        else -> DataError.Network.UNKNOWN
    }
