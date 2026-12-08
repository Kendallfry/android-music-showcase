package com.example.finalproject;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.ImageView;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.animation.LinearInterpolator;

import java.util.Timer;
import java.util.TimerTask;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ImageView record = findViewById(R.id.vinylRecord);
        ObjectAnimator spin = ObjectAnimator.ofFloat(record, "rotation", 0f, 360f);
        spin.setDuration(2000);
        spin.setRepeatCount(ValueAnimator.INFINITE);
        spin.setInterpolator(new LinearInterpolator());
        spin.start();


        // I had an idea of a spinning record for my splash activity. I found a good record image for the action and googles on how to get
        // the record to spin during the splash activity.
        // My splash delay is below as well.
        TimerTask tt = new TimerTask() {
            @Override
            public void run() {
                runOnUiThread(() -> {
                    spin.cancel();

                    Intent i = new Intent(MainActivity.this,
                            com.example.finalproject.SecondActivity.class);
                    startActivity(i);
                    finish();
                });
            }
        };

        Timer opening=new Timer();
        opening.schedule(tt, 8000);
    }
}