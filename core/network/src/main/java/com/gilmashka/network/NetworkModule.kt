package com.gilmashka.network

import android.content.Context
import android.util.Log
import com.gilmashka.gamelifier.core.network.BuildConfig
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import okhttp3.Cache
import okhttp3.Dns
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import java.io.File
import java.net.Inet4Address
import java.util.concurrent.TimeUnit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal object NetworkModule {

    private const val CACHE_DIR_NAME = "http_cache"
    private const val CACHE_SIZE_BYTES = 10L * 1024L * 1024L
    private const val CONNECT_TIMEOUT_SEC = 10L
    private const val READ_TIMEOUT_SEC = 15L
    private const val WRITE_TIMEOUT_SEC = 15L
    private const val CALL_TIMEOUT_SEC = 40L
    private const val RAWG_BASE_URL = "https://api.rawg.io/api/"
    private const val CONTENT_TYPE_JSON = "application/json"

    @Provides
    @Singleton
    fun provideJson(): Json = Json {
        ignoreUnknownKeys = true
        coerceInputValues = true
    }

    @Provides
    @Singleton
    fun provideHttpCache(
        @ApplicationContext context: Context
    ): Cache {
        val cacheDir = File(context.cacheDir, CACHE_DIR_NAME)
        return Cache(cacheDir, CACHE_SIZE_BYTES)
    }

    @Provides
    @Singleton
    fun provideHttpLoggingInterceptor(): HttpLoggingInterceptor {
        return HttpLoggingInterceptor().apply {
            level = if (BuildConfig.DEBUG){
                HttpLoggingInterceptor.Level.BODY
            } else {
                HttpLoggingInterceptor.Level.NONE
            }
        }
    }

    @Provides
    @Singleton
    @CoilOkHttp
    fun provideBaseOkHttpClient(
        loggingInterceptor: HttpLoggingInterceptor,
    ): OkHttpClient = OkHttpClient.Builder()
        .connectTimeout(CONNECT_TIMEOUT_SEC, TimeUnit.SECONDS)
        .readTimeout(READ_TIMEOUT_SEC, TimeUnit.SECONDS)
        .writeTimeout(WRITE_TIMEOUT_SEC, TimeUnit.SECONDS)
        .callTimeout(CALL_TIMEOUT_SEC, TimeUnit.SECONDS)
        .addNetworkInterceptor(loggingInterceptor)
        .dns { hostname ->
            Dns.SYSTEM.lookup(hostname).filterIsInstance<Inet4Address>()
        }
        .build()

    @Provides
    @Singleton
    @RawgOkHttp
    fun provideRawgOkHttpClient(
        @CoilOkHttp baseClient: OkHttpClient,
        cache: Cache,
        apiKeyInterceptor: RawgApiKeyInterceptor,
    ): OkHttpClient = baseClient.newBuilder()
        .cache(cache)
        .addInterceptor(apiKeyInterceptor)
        .build()

    @Provides
    @Singleton
    fun provideRawgRetrofitClient(
        json: Json,
        @RawgOkHttp okHttpClient: OkHttpClient): Retrofit =
        Retrofit.Builder()
            .client(okHttpClient)
            .baseUrl(RAWG_BASE_URL)
            .addConverterFactory(json.asConverterFactory(CONTENT_TYPE_JSON.toMediaType()))
            .build()
}