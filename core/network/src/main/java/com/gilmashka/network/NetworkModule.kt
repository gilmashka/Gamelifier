package com.gilmashka.network

import android.content.Context
import com.gilmashka.gamelifier.core.network.BuildConfig
import kotlinx.serialization.json.Json
import okhttp3.Cache
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import java.io.File
import java.util.concurrent.TimeUnit

object NetworkModule {
    private lateinit var okHttpClient: OkHttpClient
    lateinit var rawgRetrofitClient: Retrofit
         private set
    lateinit var firebaseRetrofitClient: Retrofit
         private set
    private const val API_KEY = BuildConfig.RAWG_API_KEY


    fun init(context: Context) {
        val cacheDirectory = File(context.cacheDir, "http_cache")
        val cache = Cache(cacheDirectory, 10L * 1024 * 1024)

        okHttpClient = OkHttpClient.Builder()
            .connectTimeout(10, TimeUnit.SECONDS)
            .readTimeout(15, TimeUnit.SECONDS)
            .writeTimeout(15, TimeUnit.SECONDS)
            .callTimeout(40, TimeUnit.SECONDS)
             .addNetworkInterceptor(
                  HttpLoggingInterceptor().apply {
                       level = HttpLoggingInterceptor.Level.BODY
                  }
             )
            .cache(cache)
            .build()

        val rawgOkHttpClient: OkHttpClient = okHttpClient.newBuilder()
            .addInterceptor { chain ->
                val originalRequest = chain.request()
                val newUrl = originalRequest.url.newBuilder()
                    .addQueryParameter("key", API_KEY)
                    .build()
                val newRequest = originalRequest.newBuilder()
                    .url(newUrl)
                    .build()
                chain.proceed(newRequest)
            }
            .build()

        val json = Json {
            ignoreUnknownKeys = true
            coerceInputValues = true
        }

        val mediaType: MediaType = "application/json".toMediaType()

        rawgRetrofitClient = Retrofit.Builder()
             .client(rawgOkHttpClient)
             .baseUrl("")
             .addConverterFactory(json.asConverterFactory(mediaType))
             .build()

    }
}