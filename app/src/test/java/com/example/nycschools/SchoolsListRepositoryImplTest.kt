package com.example.nycschools

import com.example.nycschools.data.remote.SchoolsDetailsApiService
import com.example.nycschools.data.remote.SchoolsListApiService
import com.example.nycschools.data.repository.SchoolsDetailsRepositoryImpl
import com.example.nycschools.data.repository.SchoolsListRepositoryImpl
import com.example.nycschools.domain.model.SchoolsDetailsData
import com.example.nycschools.domain.model.SchoolsListData
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class SchoolsListRepositoryImplTest {
    private lateinit var repository: SchoolsListRepositoryImpl
    private lateinit var apiService: SchoolsListApiService

    @Before
    fun setup() {
        apiService = mockk()
        repository = SchoolsListRepositoryImpl(apiService)
    }

    @Test
    fun `getSchoolsDetails should return list of SchoolsDetailsData`(): Unit = runTest {
        val fakeResponse = listOf(
            SchoolsListData(
                dbn = "01M292",
                schoolName = "HENRY STREET SCHOOL",
            )
        )

        coEvery { apiService.getSchoolsList() } returns fakeResponse
        val result = repository.getSchoolsList()
        assertEquals(fakeResponse, result)
    }
}