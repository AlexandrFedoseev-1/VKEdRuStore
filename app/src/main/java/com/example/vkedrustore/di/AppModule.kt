package com.example.vkedrustore.di

import com.example.vkedrustore.data.AppApi
import com.example.vkedrustore.data.AppDetailsRepositorImpl
import com.example.vkedrustore.data.AppListRepositoryImpl
import com.example.vkedrustore.domain.AppDetailsRepository
import com.example.vkedrustore.domain.AppListRepository
import com.example.vkedrustore.domain.GetAppDetailsUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {


    @Provides
    @Singleton
    fun provideAppApi(): AppApi {
        return AppApi()
    }

    @Provides
    @Singleton
    fun provideAppDetailsRepository(appApi: AppApi): AppDetailsRepository {
        return AppDetailsRepositorImpl(appApi)
    }

    @Provides
    @Singleton
    fun provideGetAppDetailsUseCase(repository: AppDetailsRepository): GetAppDetailsUseCase {
        return GetAppDetailsUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideAppListRepository(appApi: AppApi): AppListRepository {
        return AppListRepositoryImpl(appApi)
    }
}