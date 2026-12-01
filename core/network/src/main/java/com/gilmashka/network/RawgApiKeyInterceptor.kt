package com.gilmashka.network

import com.gilmashka.gamelifier.core.network.BuildConfig
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject

internal class RawgApiKeyInterceptor @Inject constructor(): Interceptor {

    private companion object {
        private const val KEY: String = "key"
    }

    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()
        val newUrl = request.url.newBuilder()
            .addQueryParameter(KEY, BuildConfig.RAWG_API_KEY)
            .build()
        val newRequest = request.newBuilder()
            .url(newUrl)
            .build()
        return chain.proceed(newRequest)
    }

}