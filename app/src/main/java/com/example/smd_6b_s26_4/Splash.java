package com.example.smd_6b_s26_4;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Splash extends AppCompatActivity {

    View first, second, third, fourth;
    Animation top_to_bottom, bouncing_ball,left_to_right;
    ImageView ivLogo;
    TextView TvSlogan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_splash);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        init();
        applyAnimation();

        new Handler().postDelayed(() -> {
                moveToDashboard();
        }, 5000);


    }

    private void moveToDashboard() {
        startActivity(new Intent(Splash.this, Dashboard.class));
        finish();
    }

    private void applyAnimation() {
        first.setAnimation(top_to_bottom);
        second.setAnimation(top_to_bottom);
        third.setAnimation(top_to_bottom);
        fourth.setAnimation(top_to_bottom);
        ivLogo.setAnimation(bouncing_ball);
        TvSlogan.setAnimation(left_to_right);
    }

    private void init()
    {

        first = findViewById(R.id.firstline);
        second = findViewById(R.id.secondline);
        third = findViewById(R.id.thirdline);
        fourth = findViewById(R.id.fourthline);
        ivLogo = findViewById(R.id.ivLogo);
        top_to_bottom =  AnimationUtils.loadAnimation(this, R.anim.top_to_bottom);
        bouncing_ball =  AnimationUtils.loadAnimation(this, R.anim.bouncing_ball);
        TvSlogan=findViewById(R.id.tvSlogan);
        left_to_right=AnimationUtils.loadAnimation(this,R.anim.left_to_right);
    }
}