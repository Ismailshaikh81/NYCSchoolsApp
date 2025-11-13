package com.example.nycschools.data.repository

import com.example.nycschools.data.remote.SchoolsDetailsApiService
import com.example.nycschools.domain.model.SchoolsDetailsData
import com.example.nycschools.domain.repository.SchoolsDetailsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Named

class SchoolsDetailsRepositoryImpl @Inject constructor(
    @Named("school_details_api")  private val schoolsDetailApi: SchoolsDetailsApiService
) : SchoolsDetailsRepository {
    override suspend fun getSchoolsDetails(): List<SchoolsDetailsData> = withContext(Dispatchers.IO) {
        schoolsDetailApi.getSchoolsDetails()
    }
}