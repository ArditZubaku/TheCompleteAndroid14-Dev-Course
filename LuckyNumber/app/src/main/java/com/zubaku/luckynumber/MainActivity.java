package com.zubaku.luckynumber;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

import android.content.Intent;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

  EditText editText;
  Button button;
  TextView textView;
  ImageView backgroundImage;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_main);

    editText = findViewById(R.id.editText);
    button = findViewById(R.id.button);
    textView = findViewById(R.id.textView);
    backgroundImage = findViewById(R.id.backgroundImage);

    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
      backgroundImage.setRenderEffect(
          RenderEffect.createBlurEffect(20.0f, 20.0f, Shader.TileMode.CLAMP));
    }

    button.setOnClickListener(
        v -> {
          String username = editText.getText().toString();

          // Explicit intent since we are navigating through components of the same app
          //          Intent intent = new Intent(this, SecondActivity.class);
          Intent intent = new Intent(getApplicationContext(), SecondActivity.class);

          // Passing the name to the second activity
          intent.putExtra("name", username);
          startActivity(intent);
        });
  }
}
