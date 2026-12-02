package com.example.primeraapp.data.commons

object DataConstantes {
    const val SHA_256_WITH_RSA = "SHA256withRSA"
    const val ERROR_PUBLIC_SIGNATURE = "Error verificando firma de clave pública"
    const val POSTS = "posts"
    const val ID = "id"
    const val AUTHORIZATION = "Authorization"
    const val CHARACTERS = "characters"
    const val BEARER_PREFIX = "Bearer "
    const val SETTINGS = "settings"
    const val KEYPAIR_ERROR = "Error al generar o recuperar el par de claves RSA"

    //Error messages
    const val CHARACTER_NOT_FOUND = "Character not found"
    const val ERROR_400 ="Solicitud incorrecta. Verifica los datos ingresados."
    const val  ERROR_401= "Usuario y/o contraseña incorrectos."
    const val ERROR_403 = "Acceso denegado. No tienes permisos para realizar esta acción."
    const val ERROR_404 = "Recurso no encontrado. Verifica la URL o el recurso solicitado."
    const val ERROR_500 = "Error interno del servidor. Intenta nuevamente más tarde."
    const val ERROR_502 = "Servicio no disponible."
    const val ERROR_503 = "Servidor en mantenimiento."
    const val ERROR_409 = "El usuario ya existe. Intenta con otro nombre de usuario."
    const val ERROR_422 = "Datos inválidos. Verifica la información."
    const val ERROR_REGISTER_400 = "Datos de registro incorrectos. Verifica todos los campos."
    const val ERROR_REGISTER_401 = "El servidor requiere autenticación para registrar. Contacta al administrador."
    const val ERROR_REGISTER_422 = "Los datos ingresados no son válidos. Verifica el formato del email y contraseña."
    const val DEFAULT_ERROR_MESSAGE = "Ocurrió un error. Intenta nuevamente."
    const val UNABLE_TO_RESOLVE_HOST = "Unable to resolve host"
    const val ERROR_UNABLE_TO_RESOLVE_HOST = "Sin conexión a internet. Verifica tu conexión."
    const val TIMEOUT = "timeout"
    const val ERROR_TIMEOUT = "Tiempo de espera agotado. Intenta de nuevo."
    const val FAILED_CONNECTION = "Failed to connect"
    const val ERROR_FAILED_CONNECTION = "No se pudo conectar al servidor. Verifica tu conexión."
    const val ERROR_RED = "Error de red: "
    const val TAG_EVENTS_REPOSITORY = "EventsRepository"
    const val TAG_SECRETS_REPOSITORY = "SecretsRepository"
    const val LOG_HTTP_ERROR = "HTTP error: %d - %s"
    const val LOG_NETWORK_ERROR = "Network error: %s"
    const val ERROR_OBTENER_SECRETOS = "Error al obtener secretos"



    //Endpoints
    const val POSTS_ID = "posts/{id}"
    const val CHARACTER_ID = "character/{id}"
    const val API_EVENTS = "/api/events"
    const val API_EVENTS_ID = "/api/events/{id}"
    const val API_EVENTS_DELETE = "/api/events/delete/{id}"
    const val API_EVENTS_UPDATE = "/api/events/update/{id}"
    const val API_SECRETS = "/api/secretos"
    const val API_SECRETS_ID = "/api/secretos/{id}"
    const val API_SECRETS_SHARE = "/api/secretos/{secretoId}/compartir"
    const val API_SECRETS_STOP_SHARE = "/api/secretos/{secretoId}/compartir/{usuarioId}"
    const val API_PUBLIC_KEY = "auth/clave-publica/{userId}"
    const val AUTH_LOGIN = "auth/login"
    const val AUTH_REGISTER = "auth/register"
    const val AUTH_REFRESH = "auth/refresh"
    const val AUTH_REGISTRAR_CLAVE_PUBLICA = "auth/registrar-clave-publica"

    const val AUTH_LOGIN_PATH = "/auth/login"
    const val AUTH_REGISTER_PATH = "/auth/register"
    const val ENDPOINT_NO_AUTH_MSG = "Endpoint sin autenticación: "
    const val TOKEN_EMPTY_MSG = "Token vacío o nulo para endpoint: "
    const val TOKEN_ADDED_MSG = "Token agregado para: "
    const val TOKEN_LOG_LENGTH = 20


    //Named
    const val AUTH_CLIENT = "authClient"
    const val HARRY_POTTER_API = "HARRY_POTTER"
    const val JSON_PLACEHOLDER_API = "jsonPlaceholder"
    const val EVENTS_API = "eventsApi"
    const val AUTH_API = "authApi"
    const val AUTH_USER_API = "authUserApi"

    //TOKENS

    const val TOKEN_KEY = "jwt_token"
    const val USER_ID_KEY = "user_id"
    const val USERNAME_KEY = "username"
    const val USER_ROLE_KEY = "user_role"
    const val USER_NOMBRE_KEY = "user_nombre"
    const val USER_EMAIL_KEY = "user_email"
    const val PUBLIC_KEY = "public_key"

    const val TAG = "CryptoManager"
    const val KEY_ALIAS = "SecretsAppKey"
    const val KEYSTORE_PROVIDER = "AndroidKeyStore"
    const val RSA_ALGORITHM = "RSA/ECB/PKCS1Padding"
    const val AES_ALGORITHM = "AES/GCM/NoPadding"
    const val GCM_TAG_LENGTH = 128
    const val IV_SIZE = 12
    const val AES_KEY_SIZE = 256
    const val RSA_KEY_SIZE = 2048
    const val RSA_KEY_FACTORY = "RSA"
    const val GENERATING_KEY_PAIR_MSG = "Generating new RSA key pair"
    const val SECRET_ID = "secretoId"
    const val USUARIO_ID = "usuarioId"
    const val USER_ID = "userId"
    const val AUTH_USUARIOS = "auth/usuarios"
    const val TREINTA = 30
    const val CERO = 0


}
