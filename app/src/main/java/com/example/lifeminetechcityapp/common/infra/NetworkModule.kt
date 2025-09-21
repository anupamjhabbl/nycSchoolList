package com.example.lifeminetechcityapp.common.infra

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/**
 * Provides methods to create and configure network-related components, specifically Retrofit.
 */
class NetworkModule {
    /**
     * Creates and configures a Retrofit client instance.
     *
     * The Retrofit client is built using the base URL and Gson converter provided by [InfraProvider].
     * @return A configured [Retrofit] instance.
     */
    fun provideRetrofitClient(): Retrofit {
        return Retrofit.Builder()
            .baseUrl(InfraProvider.getNetworkConfiguration.baseUrl)
            .addConverterFactory(GsonConverterFactory.create(InfraProvider.gson))
            .build()
    }
}
