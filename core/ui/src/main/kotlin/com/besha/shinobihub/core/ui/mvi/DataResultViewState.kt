package com.besha.shinobihub.core.ui.mvi

import com.besha.shinobihub.core.domain.util.DataResult

/** The screen state for a loaded value: the data, or the error. */
fun <T> DataResult<T>.toViewState(): CommonViewState<T> =
    when (this) {
        is DataResult.Success -> CommonViewState(data = data, isSuccess = true)
        is DataResult.Error -> CommonViewState(error = error)
    }

/** Like [toViewState], but an empty list shows as [CommonViewState.isEmpty]. */
fun <T> DataResult<List<T>>.toListViewState(): CommonViewState<List<T>> =
    when (this) {
        is DataResult.Success -> if (data.isEmpty()) CommonViewState(isEmpty = true) else CommonViewState(data = data, isSuccess = true)
        is DataResult.Error -> CommonViewState(error = error)
    }
