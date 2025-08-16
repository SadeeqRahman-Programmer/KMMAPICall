package org.example.project

import androidx.compose.ui.window.ComposeUIViewController
import org.example.project.app.initKoin

fun MainViewController() = ComposeUIViewController {
    initKoinOnce()
    App()
}

fun initKoinOnce(){
    try {
        initKoin()
    }catch (e:Exception){

    }
}

