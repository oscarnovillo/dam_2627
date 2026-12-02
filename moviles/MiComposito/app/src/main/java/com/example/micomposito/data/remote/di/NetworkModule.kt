package com.example.primeraapp.data.remote.di


import com.example.micomposito.BuildConfig
import com.example.primeraapp.data.commons.DataConstantes
import com.example.primeraapp.data.remote.api.EventsApi
import com.example.primeraapp.data.remote.api.HarryPotterRest
import com.example.primeraapp.data.remote.api.JsonPlaceholderApi
import com.example.primeraapp.data.remote.api.SecretsApi
import com.example.primeraapp.data.remote.api.UserApi
import com.example.primeraapp.data.remote.utils.AuthInterceptor
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Named
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideHttpLoggingInterceptor(): HttpLoggingInterceptor {
        return HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
    }

    @Provides
    @Singleton
    fun provideOkHttpClient(
        loggingInterceptor: HttpLoggingInterceptor,
        authInterceptor: AuthInterceptor
    ): OkHttpClient {
        return OkHttpClient.Builder()
            .addInterceptor(authInterceptor)
            .addInterceptor(loggingInterceptor)
            .connectTimeout(DataConstantes.TREINTA.toLong(), TimeUnit.SECONDS)
            .readTimeout(DataConstantes.TREINTA.toLong(), TimeUnit.SECONDS)
            .writeTimeout(DataConstantes.TREINTA.toLong(), TimeUnit.SECONDS)
            .build()
    }

    @Provides
    @Singleton
    @Named(DataConstantes.AUTH_CLIENT)
    fun provideAuthOkHttpClient(
        loggingInterceptor: HttpLoggingInterceptor
    ): OkHttpClient {
        return OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .connectTimeout(DataConstantes.TREINTA.toLong(), TimeUnit.SECONDS)
            .readTimeout(DataConstantes.TREINTA.toLong(), TimeUnit.SECONDS)
            .writeTimeout(DataConstantes.TREINTA.toLong(), TimeUnit.SECONDS)
            .build()
    }

    @Provides
    @Singleton
    @Named(DataConstantes.HARRY_POTTER_API)
    fun provideRetrofit(okHttpClient: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl(BuildConfig.BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    @Named(DataConstantes.JSON_PLACEHOLDER_API)
    fun provideRetrofitJsonPlaceHolder(okHttpClient: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl(BuildConfig.JSON_PLACEHOLDER_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
    @Provides
    @Singleton
    @Named(DataConstantes.EVENTS_API)
    fun provideEventsRetrofit(okHttpClient: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl(BuildConfig.EVENTSAPI_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    @Named(DataConstantes.AUTH_API)
    fun provideAuthRetrofit(@Named(DataConstantes.AUTH_CLIENT) okHttpClient: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl(BuildConfig.EVENTSAPI_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }



    @Provides
    @Singleton
    fun provideHarryPotterApiService(@Named(DataConstantes.HARRY_POTTER_API) retrofit: Retrofit): HarryPotterRest {
        return retrofit.create(HarryPotterRest::class.java)
    }

    @Provides
    @Singleton
    fun provideJsonPlaceholderApiService(@Named(DataConstantes.JSON_PLACEHOLDER_API) retrofit: Retrofit): JsonPlaceholderApi {
        return retrofit.create(JsonPlaceholderApi::class.java)
    }

    @Singleton
    @Provides
    fun provideEventsApiService(@Named(DataConstantes.EVENTS_API) retrofit: Retrofit): EventsApi {
        return retrofit.create(EventsApi::class.java)
    }

    @Singleton
    @Provides
    fun provideUserApiService(@Named(DataConstantes.EVENTS_API) retrofit: Retrofit): UserApi {
        return retrofit.create(UserApi::class.java)
    }

    @Singleton
    @Provides
    @Named(DataConstantes.AUTH_USER_API)
    fun provideAuthUserApiService(@Named(DataConstantes.AUTH_API) retrofit: Retrofit): UserApi {
        return retrofit.create(UserApi::class.java)
    }

    @Singleton
    @Provides
    fun provideSecretsApiService(@Named(DataConstantes.EVENTS_API) retrofit: Retrofit): SecretsApi {
        return retrofit.create(SecretsApi::class.java)
    }
}
