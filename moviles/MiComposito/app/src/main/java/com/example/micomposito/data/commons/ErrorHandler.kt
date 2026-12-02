package com.example.primeraapp.data.commons

object ErrorHandler {
    fun getErrorMessage(code: Int, defaultMessage: String = DataConstantes.DEFAULT_ERROR_MESSAGE): String {
        return when (code) {
            400 -> DataConstantes.ERROR_400
            401 -> DataConstantes.ERROR_401
            403 -> DataConstantes.ERROR_403
            404 -> DataConstantes.ERROR_404
            409 -> DataConstantes.ERROR_409
            422 -> DataConstantes.ERROR_422
            500 -> DataConstantes.ERROR_500
            502 -> DataConstantes.ERROR_502
            503 -> DataConstantes.ERROR_503
            else -> defaultMessage
        }
    }

    fun getRegisterErrorMessage(code: Int, defaultMessage: String = DataConstantes.DEFAULT_ERROR_MESSAGE): String {
        return when (code) {
            400 -> DataConstantes.ERROR_REGISTER_400
            401 -> DataConstantes.ERROR_REGISTER_401
            409 -> DataConstantes.ERROR_409
            422 -> DataConstantes.ERROR_REGISTER_422
            500 -> DataConstantes.ERROR_500
            502 -> DataConstantes.ERROR_502
            503 -> DataConstantes.ERROR_503
            else -> defaultMessage
        }
    }

    fun getNetworkErrorMessage(exception: Exception): String {
        return when {
            exception.message?.contains(DataConstantes.UNABLE_TO_RESOLVE_HOST) == true ->
                DataConstantes.ERROR_UNABLE_TO_RESOLVE_HOST
            exception.message?.contains(DataConstantes.TIMEOUT) == true ->
                DataConstantes.ERROR_TIMEOUT
            exception.message?.contains(DataConstantes.FAILED_CONNECTION) == true ->
                DataConstantes.ERROR_FAILED_CONNECTION
            else -> (DataConstantes.ERROR_RED + exception.message)
        }
    }
}

