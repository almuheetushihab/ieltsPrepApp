package com.ieltsprep.app.data.remote.api

import com.ieltsprep.app.data.remote.dto.AuthResponse
import com.ieltsprep.app.data.remote.dto.ContentVersionDto
import com.ieltsprep.app.data.remote.dto.FeedbackRequest
import com.ieltsprep.app.data.remote.dto.LoginRequest
import com.ieltsprep.app.data.remote.dto.RegisterRequest
import com.ieltsprep.app.data.remote.dto.ResourceDto
import com.ieltsprep.app.data.remote.dto.WordDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

/** Endpoints of the owner's VPS API, see section 14.2 of the SRS. */
interface ApiService {
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): AuthResponse

    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequest): AuthResponse

    @GET("content/version")
    suspend fun getContentVersion(): ContentVersionDto

    @GET("words")
    suspend fun getWords(@Query("since") sinceVersion: Int): List<WordDto>

    @GET("resources")
    suspend fun getResources(): List<ResourceDto>

    @POST("feedback")
    suspend fun sendFeedback(@Body request: FeedbackRequest)
}
