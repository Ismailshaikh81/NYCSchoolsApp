package com.example.nycschools.data.repository


import com.example.nycschools.data.remote.SchoolsListApiService
import com.example.nycschools.domain.model.SchoolsListData
import com.example.nycschools.domain.repository.SchoolsListRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Named

class SchoolsListRepositoryImpl @Inject constructor(
    @Named("schools_list_api")   private val schoolsListApi: SchoolsListApiService
) : SchoolsListRepository {
    override suspend fun getSchoolsList(): List<SchoolsListData> = withContext(Dispatchers.IO) {
        schoolsListApi.getSchoolsList()
    }
}
