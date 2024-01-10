package com.zubaku.themovieapp.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.zubaku.themovieapp.models.Movie;
import com.zubaku.themovieapp.models.repositories.MovieRepository;
import java.util.List;

public class MainActivityViewModel extends AndroidViewModel {
  // ViewModel -> suitable for non-Android-specific logic
  // AndroidViewModel -> used when viewModel class needs to access Android-specific components
  // (e.g. application context, resources, etc.)

  private final MovieRepository repository;

  public MainActivityViewModel(@NonNull Application application) {
    super(application);
    this.repository = new MovieRepository(application);
  }

  // Live data
  public LiveData<List<Movie>> getAllMovies() {
    return repository.getMutableLiveData();
  }
}
