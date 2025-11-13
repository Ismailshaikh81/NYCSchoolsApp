package com.example.nycschools.domain.usecase

import com.example.nycschools.domain.model.SchoolsListData
import com.example.nycschools.domain.repository.SchoolsListRepository
import javax.inject.Inject


class SchoolsListUseCase @Inject constructor(
    private val repository: SchoolsListRepository
) {
    suspend operator fun invoke(): List<SchoolsListData> = repository.getSchoolsList()
}
