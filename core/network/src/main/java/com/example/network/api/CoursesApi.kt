package com.example.network.api

import com.example.network.modelsDto.CoursesResponse
import retrofit2.http.GET

interface CoursesApi {
    @GET("get_courses")
    suspend fun getCourses(): CoursesResponse
}
