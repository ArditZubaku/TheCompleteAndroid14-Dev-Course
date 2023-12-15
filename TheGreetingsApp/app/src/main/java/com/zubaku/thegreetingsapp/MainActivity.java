package com.zubaku.thegreetingsapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
  EditText editText;
  Button button;
  TextView textView;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_main);

    editText = findViewById(R.id.editText);
    button = findViewById(R.id.button);
    textView = findViewById(R.id.textView);

    button.setOnClickListener(
        v -> {
          String input = editText.getText().toString();
          Toast.makeText(MainActivity.this, "Welcome" + input + " to our app", Toast.LENGTH_LONG)
              .show();
        });
  }
}
