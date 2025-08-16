package org.example.project

import android.app.Application
import org.example.project.app.initKoin
import org.example.project.utils.ContextHolder

class MainApplication: Application() {
    override fun onCreate() {
        super.onCreate()
        ContextHolder.init(this)
        initKoin()
    }
}