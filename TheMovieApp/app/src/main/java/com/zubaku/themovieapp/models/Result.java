package com.zubaku.themovieapp.models;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.List;

public class Result {

  // Specify the key name in the JSON response, if the variable is named differently
  @SerializedName("page")
  @Expose
  private Integer page;

  @SerializedName("total_pages")
  @Expose
  private Integer totalPages;

  @SerializedName("total_results")
  @Expose
  private Integer totalResults;

  @SerializedName("results")
  @Expose
  private List<Movie> results = null;

  public Result() {}

  public List<Movie> getResults() {
    return results;
  }
}
