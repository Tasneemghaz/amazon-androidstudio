package com.example.amazon;

import static android.icu.number.NumberRangeFormatter.with;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.media.Image;
import android.os.Bundle;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;

import java.util.Timer;
import java.util.TimerTask;

public class Splash extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        TimerTask task = new TimerTask() {
            @Override
            public void run() {
                finish();
                startActivity(new Intent(Splash.this,MainActivity.class));
            }
        };
        Timer opening = new Timer();
        opening.schedule(task,7000);
        @SuppressLint({"MissingInflatedId","LocalSuppress"})
        ImageView imageView =findViewById(R.id.imagegif);
        Glide.with(this)
                .load(R.drawable.amazongif)
                .into(imageView);
    }
}