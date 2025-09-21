package com.example.lifeminetechcityapp.common.infra

import com.example.lifeminetechcityapp.common.entity.NetworkConfiguration
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import org.koin.core.component.KoinComponent

/**
 * Provides infrastructure-related configurations and instances, such as network settings and Gson.
 * This object can be used as a Koin component to inject dependencies if needed.
 */
object InfraProvider : KoinComponent {
    /**
     * Lazily initialized base URL for the network API.
     */
    private val getBaseUrl by lazy {
        "https://data.cityofnewyork.us/resource/"
    }

    /**
     * Lazily initialized networkConfiguration object.
     */
    val getNetworkConfiguration by lazy {
        NetworkConfiguration(getBaseUrl)
    }

    /**
     * Lazily initialized Gson instance.
     */
    val gson: Gson by lazy {
        GsonBuilder().create()
    }
}
