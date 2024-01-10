package com.zubaku.themovieapp.views;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.zubaku.themovieapp.R;
import com.zubaku.themovieapp.databinding.MovieListItemBinding;
import com.zubaku.themovieapp.models.Movie;
import java.util.ArrayList;

public class MovieAdapter extends RecyclerView.Adapter<MovieAdapter.MovieViewHolder> {

  private final ArrayList<Movie> moviesArrayList;

  public MovieAdapter(Context context, ArrayList<Movie> moviesArrayList) {
    this.moviesArrayList = moviesArrayList;
  }

  @NonNull
  @Override
  public MovieViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

    return new MovieViewHolder(
        DataBindingUtil.inflate(
            LayoutInflater.from(/*context*/ parent.getContext()),
            R.layout.movie_list_item,
            parent,
            false));
  }

  @Override
  public void onBindViewHolder(@NonNull MovieViewHolder holder, int position) {
    holder.itemBinding.setMovie(moviesArrayList.get(position));
  }

  @Override
  public int getItemCount() {
    return moviesArrayList.size();
  }

  static class MovieViewHolder extends RecyclerView.ViewHolder {
    private final MovieListItemBinding itemBinding;

    public MovieViewHolder(MovieListItemBinding itemBinding) {
      super(itemBinding.getRoot());
      this.itemBinding = itemBinding;

      itemBinding.getRoot().setOnClickListener(v -> {});
    }
  }
}
