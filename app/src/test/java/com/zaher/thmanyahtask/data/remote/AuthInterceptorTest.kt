package com.zaher.thmanyahtask.data.remote

import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import okhttp3.Interceptor
import okhttp3.Request
import org.junit.Before
import org.junit.Test

class AuthInterceptorTest {

    private lateinit var interceptor: AuthInterceptor
    private lateinit var chain: Interceptor.Chain

    @Before
    fun setUp() {
        interceptor = AuthInterceptor()
        chain = mockk(relaxed = true)
    }

    @Test
    fun `intercept calls proceed on chain`() {
        val request = Request.Builder().url("https://test.com").build()
        every { chain.request() } returns request

        interceptor.intercept(chain)

        verify { chain.proceed(any()) }
    }
}
