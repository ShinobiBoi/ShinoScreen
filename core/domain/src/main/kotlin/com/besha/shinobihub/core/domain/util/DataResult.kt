package com.besha.shinobihub.core.domain.util

/**
 * The outcome of a repository or use case call: the data, or a [DataError].
 * Loading and idle are screen states and belong in each screen's view state, not here.
 * An empty list is a [Success]; the screen decides how to show it.
 */
sealed interface DataResult<out T> {
    data class Success<out T>(val data: T) : DataResult<T>

    data class Error(val error: DataError) : DataResult<Nothing>
}

typealias EmptyResult = DataResult<Unit>

inline fun <T, R> DataResult<T>.map(transform: (T) -> R): DataResult<R> =
    when (this) {
        is DataResult.Success -> DataResult.Success(transform(data))
        is DataResult.Error -> this
    }

fun <T> DataResult<T>.asEmptyResult(): EmptyResult = map { }

inline fun <T> DataResult<T>.onSuccess(action: (T) -> Unit): DataResult<T> {
    if (this is DataResult.Success) action(data)
    return this
}

inline fun <T> DataResult<T>.onError(action: (DataError) -> Unit): DataResult<T> {
    if (this is DataResult.Error) action(error)
    return this
}
