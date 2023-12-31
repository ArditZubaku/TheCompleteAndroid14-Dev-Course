package com.zubaku.sportsapp;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.zubaku.sportsapp.adapters.CustomAdapter;
import com.zubaku.sportsapp.models.Sport;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_main);
    // TODO: Cleanup code, every file.
    RecyclerView recyclerView = findViewById(R.id.recyclerView);
    recyclerView.setLayoutManager(new LinearLayoutManager(this));
    List<Sport> sportList = new ArrayList<>();
    sportList.add(new Sport("Football", R.drawable.football));
    sportList.add(new Sport("Basketball", R.drawable.basketball));
    sportList.add(new Sport("Volleyball", R.drawable.volley));
    sportList.add(new Sport("Tennis", R.drawable.tennis));
    sportList.add(new Sport("PingPong", R.drawable.ping));

    CustomAdapter adapter = new CustomAdapter(sportList);
    recyclerView.setAdapter(adapter);
  }
}
