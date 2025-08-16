package org.example.project.network

interface Callback<T> {
    fun onResult(result: NetworkDataResult<T>)
}