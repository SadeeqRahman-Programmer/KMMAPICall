package org.example.project.network

sealed class NetworkDataResult<out T> {
    data class Success<out T>(val data:T) : NetworkDataResult<T>()
    data class Error(val message: String) : NetworkDataResult<Nothing>()
    data class ExceptionHandler(val exception: Throwable) : NetworkDataResult<Nothing>()
    object NoInternet: NetworkDataResult<Nothing>()
}