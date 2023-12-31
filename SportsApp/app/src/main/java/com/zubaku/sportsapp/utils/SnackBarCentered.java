package com.zubaku.sportsapp.utils;

import android.content.res.Resources;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.material.snackbar.Snackbar;
import com.zubaku.sportsapp.R;

public class SnackBarCentered {

  public static Snackbar make(View view, CharSequence text, int duration) {
    Snackbar snackbar =
        Snackbar.make(view, text, duration)
            .setAnimationMode(Snackbar.ANIMATION_MODE_FADE)
            .setBackgroundTint(view.getResources().getColor(R.color.red));

    // Access the Snackbar's layout and TextView
    View snackbarLayout = snackbar.getView();

    TextView textView = snackbarLayout.findViewById(R.id.snackBarText);

    // Center the text within the TextView
    if (textView != null) {
      textView.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
      textView.setGravity(Gravity.CENTER_HORIZONTAL);
    }

    // Adjust the Snackbar layout parameters with bottom margin
    FrameLayout.LayoutParams params =
        new FrameLayout.LayoutParams(
            ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
    params.gravity = Gravity.BOTTOM | Gravity.CENTER_HORIZONTAL;
    params.bottomMargin = 20;
    snackbarLayout.setLayoutParams(params);

    return snackbar;
  }

  private static int convertDpToPixel(int dp, Resources resources) {
    return (int)
        TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, dp, resources.getDisplayMetrics());
  }
}
