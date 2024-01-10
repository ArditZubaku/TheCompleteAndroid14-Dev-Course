package com.zubaku.themovieapp.models.repositories;

import android.app.Application;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import com.zubaku.themovieapp.R;
import com.zubaku.themovieapp.models.Movie;
import com.zubaku.themovieapp.models.Result;
import com.zubaku.themovieapp.serviceapi.IMovieAPIService;
import com.zubaku.themovieapp.serviceapi.RetrofitInstance;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MovieRepository {
  // Used to abstract the data source details and provides a clean API for the ViewModel to fetch
  // and manage data

  private ArrayList<Movie> movies = new ArrayList<>();
  private final MutableLiveData<List<Movie>> mutableLiveData = new MutableLiveData<>();
  private Application application;

  public MovieRepository() {}

  public MovieRepository(Application application) {
    this.application = application;
  }

  public MutableLiveData<List<Movie>> getMutableLiveData() {
    IMovieAPIService movieAPIService = RetrofitInstance.getService();
    Call<Result> call =
        movieAPIService.getPopularMovies(
            application.getApplicationContext().getString(R.string.api_key));

    // Perform the request asynchronously in the background thread and handle the response on the
    // main (UI) thread
    call.enqueue(
        new Callback<>() {
          @Override
          public void onResponse(@NonNull Call<Result> call, @NonNull Response<Result> response) {
            Result result = response.body();
            if (result != null && result.getResults() != null) {
              movies = (ArrayList<Movie>) result.getResults();
              mutableLiveData.setValue(movies);
            }
          }

          @Override
          public void onFailure(@NonNull Call<Result> call, @NonNull Throwable t) {
            Toast.makeText(
                    application.getApplicationContext(), "Something went wrong", Toast.LENGTH_SHORT)
                .show();
          }
        });

    return mutableLiveData;
  }
}
