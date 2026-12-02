package com.example.primeraapp.data.remote.utils

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.example.primeraapp.data.commons.DataConstantes
import com.example.primeraapp.di.dataStore
import com.example.primeraapp.domain.model.userModel.UsuarioDTO
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class TokenManager @Inject constructor(@ApplicationContext private val context: Context) {

    private val TOKEN_KEY = stringPreferencesKey(DataConstantes.TOKEN_KEY)
    private val USER_ID_KEY = stringPreferencesKey(DataConstantes.USER_ID_KEY)
    private val USERNAME_KEY = stringPreferencesKey(DataConstantes.USERNAME_KEY)
    private val USER_ROLE_KEY = stringPreferencesKey(DataConstantes.USER_ROLE_KEY)
    private val USER_NOMBRE_KEY = stringPreferencesKey(DataConstantes.USER_NOMBRE_KEY)
    private val USER_EMAIL_KEY = stringPreferencesKey(DataConstantes.USER_EMAIL_KEY)
    private val PUBLIC_KEY = stringPreferencesKey(DataConstantes.PUBLIC_KEY)

    fun getToken(): Flow<String?> {
        return context.dataStore.data.map { preferences ->
            preferences[TOKEN_KEY]
        }
    }


    suspend fun saveToken(token: String) {
        context.dataStore.edit { preferences ->
            preferences[TOKEN_KEY] = token
        }
    }

    suspend fun deleteToken() {
        context.dataStore.edit { preferences ->
            preferences.remove(TOKEN_KEY)
        }
    }

    suspend fun saveUserInfo(usuario: UsuarioDTO) {
        context.dataStore.edit { preferences ->
            preferences[USER_ID_KEY] = usuario.id.toString()
            preferences[USERNAME_KEY] = usuario.username
            usuario.role?.let { preferences[USER_ROLE_KEY] = it }
            usuario.nombre?.let { preferences[USER_NOMBRE_KEY] = it }
            usuario.email?.let { preferences[USER_EMAIL_KEY] = it }
        }
    }

    fun getUserInfo(): Flow<UsuarioDTO?> {
        return context.dataStore.data.map { preferences ->
            val id = preferences[USER_ID_KEY]?.toLongOrNull()
            val username = preferences[USERNAME_KEY]

            if (id != null && username != null) {
                UsuarioDTO(
                    id = id,
                    username = username,
                    role = preferences[USER_ROLE_KEY],
                    nombre = preferences[USER_NOMBRE_KEY],
                    email = preferences[USER_EMAIL_KEY]
                )
            } else {
                null
            }
        }
    }

    suspend fun clearUserInfo() {
        context.dataStore.edit { preferences ->
            preferences.remove(USER_ID_KEY)
            preferences.remove(USERNAME_KEY)
            preferences.remove(USER_ROLE_KEY)
            preferences.remove(USER_NOMBRE_KEY)
            preferences.remove(USER_EMAIL_KEY)
        }
    }

    suspend fun savePublicKey(publicKey: String) {
        context.dataStore.edit { preferences ->
            preferences[PUBLIC_KEY] = publicKey
        }
    }

    suspend fun clearKeys() {
        context.dataStore.edit { preferences ->
            preferences.remove(PUBLIC_KEY)
        }
    }

}