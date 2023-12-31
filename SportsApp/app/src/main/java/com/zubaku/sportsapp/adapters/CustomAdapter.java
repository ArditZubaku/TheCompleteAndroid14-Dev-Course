package com.zubaku.sportsapp.adapters;

import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.zubaku.sportsapp.ItemClickListener;
import com.zubaku.sportsapp.R;
import com.zubaku.sportsapp.models.Sport;
import java.util.List;

public class CustomAdapter extends RecyclerView.Adapter<CustomAdapter.SportsViewHolder> {
  private final List<Sport> sportList;
  private static ItemClickListener clickListener;

  public void setClickListener(ItemClickListener clickListener) {
    CustomAdapter.clickListener = clickListener;
  }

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
  public void onBindViewHolder(@NonNull SportsViewHolder holder, int position) {
    // Called for each item in the list and is responsible for binding data from the Sport object to
    // the views within the ViewHolder
    Sport sport = sportList.get(position);
    holder.textView.setText(sport.sport());
    holder.imageView.setImageResource(sport.image());
  }

  @Override
  public int getItemCount() {
    return sportList.size();
  }

  public static class SportsViewHolder extends RecyclerView.ViewHolder
      implements View.OnClickListener {
    ImageView imageView;
    TextView textView;

    public SportsViewHolder(@NonNull View itemView) {
      super(itemView);
      imageView = itemView.findViewById(R.id.imageViewCard);
      if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        imageView.setRenderEffect(
            RenderEffect.createBlurEffect(10.0f, 10.0f, Shader.TileMode.CLAMP));
      }
      textView = itemView.findViewById(R.id.textView);
      itemView.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
      if (clickListener != null) {
        clickListener.onClick(v, getAdapterPosition());
      }
    }
  }
}
