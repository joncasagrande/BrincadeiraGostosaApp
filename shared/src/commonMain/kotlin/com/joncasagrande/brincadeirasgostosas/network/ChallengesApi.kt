package com.joncasagrande.brincadeirasgostosas.network

import com.joncasagrande.brincadeirasgostosas.model.Challenge
import com.joncasagrande.brincadeirasgostosas.network.utils.NetworkError
import com.joncasagrande.brincadeirasgostosas.network.utils.RequestResult
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.util.network.UnresolvedAddressException
import kotlinx.serialization.SerializationException

class ChallengesApi(
    private val httpClient: HttpClient

) {

    suspend fun censorWords(url: String ): RequestResult<List<Challenge>, NetworkError> {
        val response = try {
            httpClient.get(
                urlString = "https://www.purgomalum.com/service/json"
            ) {
                parameter("text", url)
            }
        } catch (e: UnresolvedAddressException) {
            return RequestResult.Error(NetworkError.NO_INTERNET)
        } catch (e: SerializationException) {
            return RequestResult.Error(NetworkError.SERIALIZATION)
        }

        return when (response.status.value) {
            in 200..299 -> {
                val censoredText = response.body<List<Challenge>>()
                RequestResult.Success(censoredText)
            }

            401 -> RequestResult.Error(NetworkError.UNAUTHORIZED)
            409 -> RequestResult.Error(NetworkError.CONFLICT)
            408 -> RequestResult.Error(NetworkError.REQUEST_TIMEOUT)
            413 -> RequestResult.Error(NetworkError.PAYLOAD_TOO_LARGE)
            in 500..599 -> RequestResult.Error(NetworkError.SERVER_ERROR)
            else -> RequestResult.Error(NetworkError.UNKNOWN)
        }
    }
}