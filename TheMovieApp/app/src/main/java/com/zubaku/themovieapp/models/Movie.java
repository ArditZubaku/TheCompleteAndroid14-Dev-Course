package com.zubaku.themovieapp.models;

import android.widget.ImageView;
import androidx.databinding.BaseObservable;
import androidx.databinding.Bindable;
import androidx.databinding.BindingAdapter;
import com.bumptech.glide.Glide;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.zubaku.themovieapp.BR;

// Extending this class enables automatic data binding

public class Movie extends BaseObservable {

  @SerializedName("poster_path")
  @Expose
  private String posterPath;

  //  Custom method on how to bind (set/update) the data
  @BindingAdapter({"posterPath"})
  public static void loadImage(ImageView imageView, String imageURL) {
    String imagePath = "https://image.tmdb.org/t/p/w500" + imageURL;
    Glide.with(imageView.getContext()).load(imagePath).into(imageView);
  }

  @SerializedName("title")
  @Expose
  private String title;

  @SerializedName("vote_average")
  @Expose
  private Double voteAverage;

  public String getPosterPath() {
    return posterPath;
  }

  public void setPosterPath(String posterPath) {
    this.posterPath = posterPath;
  }

  // Annotate it as bindable
  @Bindable
  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
    // Call notifyProperty on every setter method of bindable fields
    notifyPropertyChanged(BR.title);
  }

  @Bindable
  public Double getVoteAverage() {
    return voteAverage;
  }

  public void setVoteAverage(Double voteAverage) {
    this.voteAverage = voteAverage;
    notifyPropertyChanged(BR.voteAverage);
  }
}
