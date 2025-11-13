package com.example.nycschools.di


import com.example.nycschools.data.repository.SchoolsDetailsRepositoryImpl
import com.example.nycschools.data.repository.SchoolsListRepositoryImpl
import com.example.nycschools.domain.repository.SchoolsDetailsRepository
import com.example.nycschools.domain.repository.SchoolsListRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindSchoolsListRepository(
        impl: SchoolsListRepositoryImpl
    ): SchoolsListRepository

    @Binds
    @Singleton
    abstract fun bindSchoolsDetailRepository(
        impl: SchoolsDetailsRepositoryImpl
    ): SchoolsDetailsRepository
}
