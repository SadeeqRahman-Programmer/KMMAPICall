package org.example.project.utils

import android.content.Context

object ContextHolder {
    private var appContext: Context? = null

    fun init(context: Context) {
        appContext = context.applicationContext
    }

    fun get(): Context {
        return appContext ?: throw IllegalStateException("ContextHolder is not initialized")
    }
}