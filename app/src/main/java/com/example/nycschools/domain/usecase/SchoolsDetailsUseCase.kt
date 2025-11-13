package com.example.nycschools.domain.usecase

import com.example.nycschools.domain.model.SchoolsDetailsData
import com.example.nycschools.domain.repository.SchoolsDetailsRepository
import javax.inject.Inject

class SchoolsDetailsUseCase @Inject constructor(
    private val repository: SchoolsDetailsRepository
) {
    suspend operator fun invoke(): List<SchoolsDetailsData> = repository.getSchoolsDetails()
}