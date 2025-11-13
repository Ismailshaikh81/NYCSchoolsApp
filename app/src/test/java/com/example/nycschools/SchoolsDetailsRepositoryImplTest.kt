package com.example.nycschools

import com.example.nycschools.data.remote.SchoolsDetailsApiService
import com.example.nycschools.data.repository.SchoolsDetailsRepositoryImpl
import com.example.nycschools.domain.model.SchoolsDetailsData
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class SchoolsDetailsRepositoryImplTest {
    private lateinit var repository: SchoolsDetailsRepositoryImpl
    private lateinit var apiService: SchoolsDetailsApiService

    @Before
    fun setup() {
        apiService = mockk()
        repository = SchoolsDetailsRepositoryImpl(apiService)
    }

    @Test
    fun `getSchoolsDetails should return list of SchoolsDetailsData`(): Unit = runTest {
        val fakeResponse = listOf(
            SchoolsDetailsData(
                dbn = "01M292",
                schoolName = "HENRY STREET SCHOOL",
                numOfSatTestTakers = "29",
                satCriticalReadingAvgScore = "355",
                satMathAvgScore = "404",
                satWritingAvgScore = "363"
            )
        )

        coEvery { apiService.getSchoolsDetails() } returns fakeResponse
        val result = repository.getSchoolsDetails()
        assertEquals(fakeResponse, result)
    }
}