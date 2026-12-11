package com.besha.shinobihub.core.data.di

import com.besha.shinobihub.core.data.connectivity.ConnectivityManagerNetworkMonitor
import com.besha.shinobihub.core.data.movie.MovieRepositoryImpl
import com.besha.shinobihub.core.data.tv.TvRepositoryImpl
import com.besha.shinobihub.core.data.person.PersonRepositoryImpl
import com.besha.shinobihub.core.data.multi.MultiMediaRepositoryImpl
import com.besha.shinobihub.core.data.genre.GenreRepositoryImpl
import com.besha.shinobihub.core.data.account.AccountRepositoryImpl
import com.besha.shinobihub.core.data.auth.AuthRepositoryImpl
import com.besha.shinobihub.core.data.session.SessionRepositoryImpl
import com.besha.shinobihub.core.domain.NetworkMonitor
import com.besha.shinobihub.core.domain.repository.MovieRepository
import com.besha.shinobihub.core.domain.repository.TvRepository
import com.besha.shinobihub.core.domain.repository.PersonRepository
import com.besha.shinobihub.core.domain.repository.MultiMediaRepository
import com.besha.shinobihub.core.domain.repository.GenreRepository
import com.besha.shinobihub.core.domain.repository.AccountRepository
import com.besha.shinobihub.core.domain.repository.AuthRepository
import com.besha.shinobihub.core.domain.repository.SessionRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal abstract class DataModule {
    @Binds
    abstract fun bindMovieRepository(impl: MovieRepositoryImpl): MovieRepository

    @Binds
    abstract fun bindTvRepository(impl: TvRepositoryImpl): TvRepository

    @Binds
    abstract fun bindPersonRepository(impl: PersonRepositoryImpl): PersonRepository

    @Binds
    abstract fun bindMultiMediaRepository(impl: MultiMediaRepositoryImpl): MultiMediaRepository

    @Binds
    abstract fun bindGenreRepository(impl: GenreRepositoryImpl): GenreRepository

    @Binds
    abstract fun bindAccountRepository(impl: AccountRepositoryImpl): AccountRepository

    @Binds
    abstract fun bindAuthRepository(impl: AuthRepositoryImpl): AuthRepository

    @Binds
    @Singleton
    abstract fun bindSessionRepository(impl: SessionRepositoryImpl): SessionRepository

    @Binds
    abstract fun bindNetworkMonitor(impl: ConnectivityManagerNetworkMonitor): NetworkMonitor
}
