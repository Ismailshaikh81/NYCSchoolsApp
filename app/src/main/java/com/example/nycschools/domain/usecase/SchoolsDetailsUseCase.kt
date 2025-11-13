package com.example.nycschools.domain.usecase

import com.example.nycschools.domain.model.SchoolsDetailsData
import com.example.nycschools.domain.model.SchoolsListData
import com.example.nycschools.domain.repository.SchoolsDetailsRepository
import com.example.nycschools.domain.repository.SchoolsListRepository
import javax.inject.Inject

class SchoolsDetailsUseCase @Inject constructor(
    private val repository: SchoolsDetailsRepository
) {
    suspend operator fun invoke(): List<SchoolsDetailsData> = repository.getSchoolsDetails()
}