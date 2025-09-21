package com.example.lifeminetechcityapp.common.infra

/**
 * Provides a simple way to create Retrofit service instances.
 * This object encapsulates the creation of Retrofit services using [NetworkModule].
 */
object Network {
    /**
     * Creates a Retrofit service instance for the given service interface.
     *
     * This function initializes a [NetworkModule] to get a Retrofit client
     * and then creates an implementation of the API endpoints defined by the [service] interface.
     *
     * @param T The type of the Retrofit service interface to create.
     * @param service The Class object of the Retrofit service interface.
     * @return An instance of the Retrofit service interface [T].
     */
    fun <T> create(
        service: Class<T>
    ): T {
        val networkModule = NetworkModule()
        return networkModule.provideRetrofitClient().create(service)
    }
}
