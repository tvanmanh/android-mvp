package com.example.mvp.android.model.services.rest

import com.example.mvp.android.app.constants.ConfigENV
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory
import retrofit2.converter.gson.GsonConverterFactory

object RestAPIClient {
    private val TAG = "RestAPIClient"

    private var retrofit: Retrofit? = null

    fun getClient(): Retrofit? {

        //Logging HTTP
        val interceptor = createInterceptor()

        //Timeout & Logging Builder
        val client = createOkHttpClient(interceptor)

        // Retrofit Builder
        retrofit = createRetrofit(client)

        return retrofit
    }

    private fun createInterceptor(): HttpLoggingInterceptor {
        val interceptor = HttpLoggingInterceptor()
        interceptor.level = HttpLoggingInterceptor.Level.BODY
        return interceptor
    }

    private fun createOkHttpClient(interceptor: HttpLoggingInterceptor): OkHttpClient {
        return OkHttpClient.Builder()
            .connectTimeout(ConfigENV.CONNECTION_TIMEOUT, java.util.concurrent.TimeUnit.SECONDS)
            .readTimeout(ConfigENV.READ_TIMEOUT, java.util.concurrent.TimeUnit.SECONDS)
            .addInterceptor(interceptor)
            .build()
    }

    private fun createRetrofit(client: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl(ConfigENV.BASE_REST_URL)
            .addCallAdapterFactory(RxJava2CallAdapterFactory.create())
            .addConverterFactory(GsonConverterFactory.create())
            .client(client)
            .build()
    }
}