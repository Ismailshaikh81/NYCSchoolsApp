package com.example.nycschools.domain.repository

import com.example.nycschools.domain.model.SchoolsListData


interface SchoolsListRepository {
    suspend fun getSchoolsList(): List<SchoolsListData>
}
