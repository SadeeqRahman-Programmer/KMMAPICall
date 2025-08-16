package org.example.project.app

import androidx.lifecycle.viewmodel.viewModelFactory
import org.example.project.network.ApiClient
import org.example.project.respository.ProductsRepository
import org.example.project.utils.CoroutinesDispatcherProvider
import org.example.project.utils.DefaultCoroutineDispatcherProvider
import org.example.project.viewmodels.ProductViewModel
import org.koin.core.context.startKoin
import org.koin.dsl.module


val appModule = module {

    single { ApiClient.client }
    single <CoroutinesDispatcherProvider> { DefaultCoroutineDispatcherProvider() }
    single { ProductsRepository(get(), get()) }

    viewModelFactory { ProductViewModel() }
}


fun initKoin() {
    startKoin {
       modules( appModule)
    }
}