package com.zubaku.marketapp.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.zubaku.marketapp.R;
import com.zubaku.marketapp.interfaces.ItemClickListener;
import com.zubaku.marketapp.models.Item;
import java.util.List;

public class CustomAdapter extends RecyclerView.Adapter<CustomAdapter.ViewHolder> {
  private List<Item> itemList;
  public ItemClickListener clickListener;

  public void setClickListener(ItemClickListener clickListener) {
    this.clickListener = clickListener;
  }

  public CustomAdapter(List<Item> itemList) {
    this.itemList = itemList;
  }

  @NonNull
  @Override
  public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
    // Responsible for creating new ViewHolders for the items
    View itemView =
        LayoutInflater.from(parent.getContext()).inflate(R.layout.item_layout, parent, false);
    return new ViewHolder(itemView);
  }

  @Override
  public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
    // Responsible for binding the data from the dataset to the views within the ViewHolder
    Item item = itemList.get(position);
    holder.title.setText(item.getItemName());
    holder.description.setText(item.getItemDescription());
    holder.imageView.setImageResource(item.getItemImage());
  }

  @Override
  public int getItemCount() {
    // Returns the total number of items in the dataset
    return itemList.size();
  }

  // Holds references to the views within the item layout
  public class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
    ImageView imageView;
    TextView title, description;

    public ViewHolder(@NonNull View itemView) {
      super(itemView);
      // You find the references only once, since inside constructor, and then use this class as a
      // cache
      imageView = itemView.findViewById(R.id.imageView);
      title = itemView.findViewById(R.id.title);
      description = itemView.findViewById(R.id.description);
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
