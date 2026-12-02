package com.example.primeraapp.data.remote.utils

import android.util.Log
import com.example.primeraapp.data.commons.DataConstantes
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject

class AuthInterceptor @Inject constructor(
    private val tokenManager: TokenManager,
): Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()
        val path = request.url.encodedPath

        val isLoginEndpoint = path == DataConstantes.AUTH_LOGIN_PATH
        val isRegisterEndpoint = path == DataConstantes.AUTH_REGISTER_PATH

        if (isLoginEndpoint || isRegisterEndpoint) {
            Log.d(DataConstantes.TAG, DataConstantes.ENDPOINT_NO_AUTH_MSG + path)
            return chain.proceed(request)
        }

        val token = runBlocking {
            tokenManager.getToken().first()
        }

        if (token.isNullOrEmpty()) {
            Log.w(DataConstantes.TAG, DataConstantes.TOKEN_EMPTY_MSG + path)
        } else {
            Log.d(DataConstantes.TAG, DataConstantes.TOKEN_ADDED_MSG + path + token.take(DataConstantes.TOKEN_LOG_LENGTH) )
        }

        val newRequest = if (!token.isNullOrEmpty()) {
            request.newBuilder()
                .header(DataConstantes.AUTHORIZATION, DataConstantes.BEARER_PREFIX + token)
                .build()
        } else {
            request
        }
        return chain.proceed(newRequest)
    }
}