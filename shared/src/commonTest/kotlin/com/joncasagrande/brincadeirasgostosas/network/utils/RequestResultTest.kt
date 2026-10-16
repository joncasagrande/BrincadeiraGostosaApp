package com.joncasagrande.brincadeirasgostosas.network.utils

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertSame
import kotlin.test.assertTrue

class RequestResultTest {

    @Test
    fun mapTransformsSuccessfulData() {
        val result: RequestResult<Int, NetworkError> = RequestResult.Success(4)

        assertEquals(RequestResult.Success("value=4"), result.map { "value=$it" })
    }

    @Test
    fun mapPreservesErrors() {
        val result: RequestResult<Int, NetworkError> =
            RequestResult.Error(NetworkError.NO_INTERNET)

        assertEquals(RequestResult.Error(NetworkError.NO_INTERNET), result.map { it.toString() })
    }

    @Test
    fun successAndErrorCallbacksOnlyRunForTheirMatchingResult() {
        val success: RequestResult<Int, NetworkError> = RequestResult.Success(7)
        val error: RequestResult<Int, NetworkError> =
            RequestResult.Error(NetworkError.SERVER_ERROR)
        var successCalls = 0
        var errorCalls = 0

        assertSame(success, success.onSuccess { successCalls += it })
        assertSame(success, success.onError { errorCalls++ })
        assertSame(error, error.onSuccess { successCalls += it })
        assertSame(error, error.onError { errorCalls++ })

        assertEquals(7, successCalls)
        assertEquals(1, errorCalls)
    }

    @Test
    fun requestResultExposesTheExpectedVariant() {
        val success: RequestResult<Int, NetworkError> = RequestResult.Success(1)
        val error: RequestResult<Int, NetworkError> = RequestResult.Error(NetworkError.UNKNOWN)

        assertTrue(success is RequestResult.Success)
        assertFalse(success is RequestResult.Error)
        assertTrue(error is RequestResult.Error)
    }
}
