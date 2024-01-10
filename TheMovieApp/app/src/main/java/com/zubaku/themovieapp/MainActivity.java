package com.zubaku.themovieapp;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.zubaku.themovieapp.databinding.ActivityMainBinding;
import com.zubaku.themovieapp.models.Movie;
import com.zubaku.themovieapp.viewmodel.MainActivityViewModel;
import com.zubaku.themovieapp.views.MovieAdapter;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
  private ArrayList<Movie> movies;
  private ActivityMainBinding mainBinding;
  private MainActivityViewModel mainActivityViewModel;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_main);

    mainBinding = DataBindingUtil.setContentView(this, R.layout.activity_main);
    mainActivityViewModel = new ViewModelProvider(this).get(MainActivityViewModel.class);

    getPopularMovies();

    SwipeRefreshLayout swipeRefreshLayout = mainBinding.swipeRefreshLayout;
    swipeRefreshLayout.setColorSchemeResources(R.color.black);
    swipeRefreshLayout.setOnRefreshListener(this::getPopularMovies);
  }

  private void getPopularMovies() {
    mainActivityViewModel
        .getAllMovies()
        .observe(
            this,
            movieList -> {
              movies = (ArrayList<Movie>) movieList;
              displayMoviesInRecyclerView();
            });
  }

  @SuppressLint("NotifyDataSetChanged")
  private void displayMoviesInRecyclerView() {
    RecyclerView recyclerView = mainBinding.recyclerView;

    MovieAdapter movieAdapter = new MovieAdapter(this, movies);
    recyclerView.setAdapter(movieAdapter);
    recyclerView.setItemAnimator(new DefaultItemAnimator());
    recyclerView.setLayoutManager(new GridLayoutManager(this, 2));

    movieAdapter.notifyDataSetChanged();
  }
}
