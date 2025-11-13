package com.example.nycschools.data.remote

import com.example.nycschools.domain.model.SchoolsListData
import retrofit2.http.GET


interface SchoolsListApiService {
    @GET("s3k6-pzi2.json")
    suspend fun getSchoolsList(): List<SchoolsListData>
}
