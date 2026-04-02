package com.example.vkedrustore.di

import android.app.Application
import androidx.room.Room
import com.example.vkedrustore.data.AppApi
import com.example.vkedrustore.data.AppDetailsMapper
import com.example.vkedrustore.data.AppDetailsRepositorImpl
import com.example.vkedrustore.data.AppListRepositoryImpl
import com.example.vkedrustore.data.db.AppDatabase
import com.example.vkedrustore.data.db.AppDetailsDao
import com.example.vkedrustore.data.db.AppDetailsEntityMapper
import com.example.vkedrustore.domain.AppDetailsRepository
import com.example.vkedrustore.domain.AppListRepository
import com.example.vkedrustore.domain.GetAppDetailsUseCase
import com.example.vkedrustore.domain.ToggleWishlistUseCase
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
    fun provideDatabase(app: Application): AppDatabase {
        return Room.databaseBuilder(
            app,
            AppDatabase::class.java,
            AppDatabase.DATABASE_NAME
        ).addMigrations(AppDatabase.MIGRATION_1_2).build()
    }

    @Provides
    @Singleton
    fun providesAppDetailsDao(database: AppDatabase): AppDetailsDao{
        return database.appDetailsDao()
    }

    @Provides
    @Singleton
    fun provideAppDetailsEntityMapper(): AppDetailsEntityMapper {
        return AppDetailsEntityMapper()
    }

    @Provides
    @Singleton
    fun provideAppDetailsMapper(): AppDetailsMapper {
        return AppDetailsMapper()
    }

    @Provides
    @Singleton
    fun provideAppDetailsRepository(
        appApi: AppApi,
        dao: AppDetailsDao,
        mapper: AppDetailsMapper,
        entityMapper: AppDetailsEntityMapper
        ): AppDetailsRepository {
        return AppDetailsRepositorImpl(appApi,dao,mapper,entityMapper)
    }

    @Provides
    @Singleton
    fun provideGetAppDetailsUseCase(repository: AppDetailsRepository): GetAppDetailsUseCase {
        return GetAppDetailsUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideToggleWishlistUseCase(repository: AppDetailsRepository): ToggleWishlistUseCase {
        return ToggleWishlistUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideAppListRepository(appApi: AppApi): AppListRepository {
        return AppListRepositoryImpl(appApi)
    }
}