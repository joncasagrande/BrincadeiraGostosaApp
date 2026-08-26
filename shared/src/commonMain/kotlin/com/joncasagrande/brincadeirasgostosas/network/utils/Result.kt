package com.joncasagrande.brincadeirasgostosas.network.utils

sealed interface RequestResult<out D, out E: Error> {
    data class Success<out D>(val data: D): RequestResult<D, Nothing>
    data class Error<out E: NetworkError>(val error: E): RequestResult<Nothing, E>
}

inline fun <T, E: NetworkError, R> RequestResult<T, E>.map(map: (T) -> R): RequestResult<R, E> {
    return when(this) {
        is RequestResult.Error -> RequestResult.Error(error)
        is RequestResult.Success -> RequestResult.Success(map(data))
    }
}


inline fun <T, E: Error> RequestResult<T, E>.onSuccess(action: (T) -> Unit): RequestResult<T, E> {
    return when(this) {
        is RequestResult.Error -> this
        is RequestResult.Success -> {
            action(data)
            this
        }
    }
}
inline fun <T, E: Error> RequestResult<T, E>.onError(action: (E) -> Unit): RequestResult<T, E> {
    return when(this) {
        is RequestResult.Error -> {
            action(error)
            this
        }
        is RequestResult.Success -> this
    }
}

typealias EmptyResult<E> = RequestResult<Unit, E>