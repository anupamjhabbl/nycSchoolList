package com.example.lifeminetechcityapp.common.di_modules

import com.example.lifeminetechcityapp.common.infra.Network
import com.example.lifeminetechcityapp.features.school.data.client.SchoolClient
import com.example.lifeminetechcityapp.features.school.data.repositoryImpl.SchoolNetwork
import com.example.lifeminetechcityapp.features.school.domain.repository.SchoolRepository
import com.example.lifeminetechcityapp.features.school.domain.usecases.SchoolDataUseCase
import com.example.lifeminetechcityapp.features.school.viewModels.SchoolViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

/**
 * Koin module that provides dependencies for the application.
 * This module defines how different components of the application, such as ViewModels,
 * UseCases, Repositories, and network clients, are instantiated and injected.
 */
val appModule = module {
    single<SchoolClient> { Network.create(SchoolClient::class.java) }
    single<SchoolRepository> { SchoolNetwork(get()) }
    single<SchoolDataUseCase> { SchoolDataUseCase(get()) }
    viewModel { SchoolViewModel(get()) }
}
