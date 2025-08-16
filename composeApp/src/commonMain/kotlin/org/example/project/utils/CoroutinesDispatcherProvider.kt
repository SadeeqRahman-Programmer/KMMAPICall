package org.example.project.utils

import kotlinx.coroutines.CoroutineDispatcher

interface CoroutinesDispatcherProvider {
    val io: CoroutineDispatcher
    val main: CoroutineDispatcher
    val default: CoroutineDispatcher
}