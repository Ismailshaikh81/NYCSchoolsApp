package com.example.nycschools.data.remote

import com.example.nycschools.domain.model.SchoolsDetailsData
import retrofit2.http.GET

interface SchoolsDetailsApiService {
    @GET("f9bf-2cp4.json")
    suspend fun getSchoolsDetails(): List<SchoolsDetailsData>
}