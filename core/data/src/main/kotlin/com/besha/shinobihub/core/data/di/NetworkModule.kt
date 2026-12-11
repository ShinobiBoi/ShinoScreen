package com.besha.shinobihub.core.data.di

import com.besha.shinobihub.core.data.movie.MovieApi
import com.besha.shinobihub.core.data.tv.TvApi
import com.besha.shinobihub.core.data.person.PersonApi
import com.besha.shinobihub.core.data.multi.MultiMediaApi
import com.besha.shinobihub.core.data.genre.GenreApi
import com.besha.shinobihub.core.data.account.AccountApi
import com.besha.shinobihub.core.data.auth.AuthApi
import com.besha.shinobihub.core.data.network.ApiKeyInterceptor
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import kotlinx.serialization.json.Json
import okhttp3.MediaType
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import retrofit2.create

@Module
@InstallIn(SingletonComponent::class)
internal object NetworkModule {
    private const val BASE_URL = "https://api.themoviedb.org/3/"

    @Provides
    @Singleton
    fun provideJson(): Json =
        Json {
            // TMDB sends many fields the app doesn't use.
            ignoreUnknownKeys = true
            // A null where a non-null default exists falls back to the default instead of failing.
            coerceInputValues = true
            // Leave optional request fields (e.g. MarkRequest.watchlist) out of the body.
            explicitNulls = false
        }

    @Provides
    @Singleton
    fun provideOkHttpClient(apiKeyInterceptor: ApiKeyInterceptor): OkHttpClient =
        OkHttpClient.Builder()
            .addInterceptor(apiKeyInterceptor)
            .build()

    @Provides
    @Singleton
    fun provideRetrofit(
        okHttpClient: OkHttpClient,
        json: Json,
    ): Retrofit =
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(json.asConverterFactory(MediaType.get("application/json")))
            .build()

    @Provides
    @Singleton
    fun provideMovieApi(retrofit: Retrofit): MovieApi = retrofit.create()

    @Provides
    @Singleton
    fun provideTvApi(retrofit: Retrofit): TvApi = retrofit.create()

    @Provides
    @Singleton
    fun providePersonApi(retrofit: Retrofit): PersonApi = retrofit.create()

    @Provides
    @Singleton
    fun provideMultiMediaApi(retrofit: Retrofit): MultiMediaApi = retrofit.create()

    @Provides
    @Singleton
    fun provideGenreApi(retrofit: Retrofit): GenreApi = retrofit.create()

    @Provides
    @Singleton
    fun provideAccountApi(retrofit: Retrofit): AccountApi = retrofit.create()

    @Provides
    @Singleton
    fun provideAuthApi(retrofit: Retrofit): AuthApi = retrofit.create()
}
