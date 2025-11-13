package com.example.nycschools.domain.repository

import com.example.nycschools.domain.model.SchoolsDetailsData

interface SchoolsDetailsRepository {
    suspend fun getSchoolsDetails(): List<SchoolsDetailsData>
}