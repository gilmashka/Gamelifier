package com.gilmashka.gamelifier.feature.catalog.api.domain.model

sealed interface DataResult<out T> {
    data class Success<T>(val data: T) : DataResult<T>
    data class ApiError(val code: Int, val message: String?) : DataResult<Nothing>
    data object NetworkError : DataResult<Nothing>
    data class UnknownError(val throwable: Throwable) : DataResult<Nothing>
}