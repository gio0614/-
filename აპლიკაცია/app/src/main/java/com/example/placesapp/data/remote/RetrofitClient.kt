package com.example.placesapp.data.remote

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

/**
 * RetrofitClient — აწყობს Retrofit-სა და OkHttp-ს (Mock API-სთვის).
 *
 * BASE_URL — შენი Mock API-ს მისამართი.
 * ჩაანაცვლე mockapi.io / beeceptor-ზე შექმნილი შენი endpoint-ით.
 * მაგ: https://<projectId>.mockapi.io/api/v1/
 *
 * OkHttp-ს ვამატებთ logging interceptor-ს და timeout-ებს.
 */
object RetrofitClient {

    // TODO: ჩაანაცვლე შენი mock endpoint-ით (README-ში ახსნილია).
    private const val BASE_URL = "https://6600000000000000.mockapi.io/api/v1/"

    private val okHttpClient: OkHttpClient by lazy {
        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
        OkHttpClient.Builder()
            .addInterceptor(logging)
            .connectTimeout(15, TimeUnit.SECONDS)
            .readTimeout(15, TimeUnit.SECONDS)
            .build()
    }

    val apiService: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}
