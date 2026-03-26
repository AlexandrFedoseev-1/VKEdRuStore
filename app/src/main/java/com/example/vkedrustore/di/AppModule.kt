package com.example.vkedrustore.di

import com.example.vkedrustore.data.AppApi
import com.example.vkedrustore.data.AppDetailsRepositorImpl
import com.example.vkedrustore.data.AppListRepositoryImpl
import com.example.vkedrustore.domain.AppDetailsRepository
import com.example.vkedrustore.domain.AppListRepository
import com.example.vkedrustore.domain.GetAppDetailsUseCase
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {


    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl(AppApi.BASE_URL)
            .addConverterFactory(Json.asConverterFactory("application/json".toMediaType()))
            .build()
    }
    @Provides
    @Singleton
    fun provideAppApi(retrofit: Retrofit): AppApi {
        return retrofit.create(AppApi::class.java)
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