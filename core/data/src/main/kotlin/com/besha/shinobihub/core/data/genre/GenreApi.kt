package com.besha.shinobihub.core.data.genre

import retrofit2.Response
import retrofit2.http.GET

internal interface GenreApi {
    @GET("genre/movie/list")
    suspend fun getMovieGenres(): Response<GenreResponse>
}
