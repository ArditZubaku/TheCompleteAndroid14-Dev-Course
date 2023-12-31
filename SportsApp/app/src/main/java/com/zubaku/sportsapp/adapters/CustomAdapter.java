package com.zubaku.sportsapp.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.zubaku.sportsapp.R;
import com.zubaku.sportsapp.models.Sport;
import java.util.List;

public class CustomAdapter extends RecyclerView.Adapter<CustomAdapter.SportsViewHolder> {
  private List<Sport> sportList;

  public CustomAdapter(List<Sport> sportList) {
    this.sportList = sportList;
  }

  @NonNull
  @Override
  public SportsViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
    View itemView =
        LayoutInflater.from(parent.getContext()).inflate(R.layout.card_item_layout, parent, false);

    return new SportsViewHolder(itemView);
  }

  @Override
  public void onBindViewHolder(@NonNull SportsViewHolder holder, int position) {}

  @Override
  public int getItemCount() {
    return sportList.size();
  }

  public static class SportsViewHolder extends RecyclerView.ViewHolder {

    public SportsViewHolder(@NonNull View itemView) {
      super(itemView);
    }
  }
}
