package com.zubaku.sportsapp;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.snackbar.Snackbar;
import com.zubaku.sportsapp.adapters.CustomAdapter;
import com.zubaku.sportsapp.models.Sport;
import com.zubaku.sportsapp.utils.SnackBarCentered;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity implements ItemClickListener {

  private List<Sport> sportList;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_main);
    RecyclerView recyclerView = findViewById(R.id.recyclerView);
    recyclerView.setLayoutManager(new LinearLayoutManager(this));
    sportList = new ArrayList<>();
    sportList.add(new Sport("Football", R.drawable.football));
    sportList.add(new Sport("Basketball", R.drawable.basketball));
    sportList.add(new Sport("Volleyball", R.drawable.volley));
    sportList.add(new Sport("Tennis", R.drawable.tennis));
    sportList.add(new Sport("PingPong", R.drawable.ping));

    CustomAdapter adapter = new CustomAdapter(sportList);
    recyclerView.setAdapter(adapter);
    adapter.setClickListener(this);
  }

  @Override
  public void onClick(View view, int position) {
    //    Toast.makeText(this, sportList.get(position).sport(), Toast.LENGTH_SHORT).show();
    SnackBarCentered.make(view, sportList.get(position).sport(), Snackbar.LENGTH_SHORT).show();
  }
}
