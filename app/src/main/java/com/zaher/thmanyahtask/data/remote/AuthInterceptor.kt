package com.zaher.thmanyahtask.data.remote

import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject

class AuthInterceptor @Inject constructor() : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request().newBuilder()
            // Add headers here if needed
            // .addHeader("Authorization", "Bearer token")
            .build()
        return chain.proceed(request)
    }
}
