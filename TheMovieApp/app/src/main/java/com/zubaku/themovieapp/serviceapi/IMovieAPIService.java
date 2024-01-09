package com.zubaku.themovieapp.serviceapi;

import com.zubaku.themovieapp.models.Result;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface IMovieAPIService {
  // The service interface defines the structure and behaviour of the API requests.
  // Acts as a bridge between the app and the API

  @GET("movie/popular")
  Call<Result> getPopularMovies(@Query("api_key") String apiKey);
}
