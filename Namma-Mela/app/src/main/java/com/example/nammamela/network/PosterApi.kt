package com.example.nammamela.network

import retrofit2.http.Body
import retrofit2.http.POST

data class PosterRequest(val prompt: String)
data class PosterResponse(val imageUrl: String?)

interface PosterApi {
    @POST("generate")
    suspend fun generatePoster(@Body request: PosterRequest): PosterResponse
}
