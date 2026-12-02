package com.example.primeraapp.data.remote.utils

import com.example.primeraapp.data.commons.DataConstantes
import com.example.primeraapp.data.remote.api.UserApi
import com.example.primeraapp.domain.model.userModel.LoginResponse
import dagger.Lazy
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import okhttp3.*
import okhttp3.logging.HttpLoggingInterceptor
import javax.inject.Inject

class AuthAuthenticator @Inject constructor(
    private val tokenManager: TokenManager,
    private val service: Lazy<UserApi>,
): Authenticator {

    override fun authenticate(route: Route?, response: Response): Request? {
        val token = runBlocking {
            tokenManager.getToken().first()
        }
        return runBlocking {
            val newToken = getNewToken(token)

            if (!newToken.isSuccessful || newToken.body() == null) {
                tokenManager.deleteToken()
            }

            newToken.body()?.let { loginResponse ->
                loginResponse.token?.let { newAccessToken ->
                    tokenManager.saveToken(newAccessToken)
                    response.request.newBuilder()
                        .header(DataConstantes.AUTHORIZATION, DataConstantes.BEARER_PREFIX + newAccessToken)
                        .build()
                }
            }
        }
    }

    private suspend fun getNewToken(refreshToken: String?): retrofit2.Response<LoginResponse> {
        val loggingInterceptor = HttpLoggingInterceptor()
        loggingInterceptor.level = HttpLoggingInterceptor.Level.BODY
        return service.get().refreshToken(DataConstantes.BEARER_PREFIX + refreshToken )
    }
}