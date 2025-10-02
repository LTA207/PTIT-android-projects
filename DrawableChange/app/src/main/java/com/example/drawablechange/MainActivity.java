package com.example.drawablechange;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button btnFB, btnTwitter;
    ImageView imgView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        anhXa();
        changeDrawable();
    }

    void anhXa() {
        btnFB = findViewById(R.id.btnFB);
        btnTwitter = findViewById(R.id.btnTwitter);
        imgView = findViewById(R.id.imgView);
    }

    void showFB() {
        imgView.setImageResource(R.drawable.fb);
    }

    void showTwitter() {
        imgView.setImageResource(R.drawable.twitter);
    }

    void changeDrawable() {
        btnFB.setOnClickListener(v -> showFB());
        btnTwitter.setOnClickListener(v -> showTwitter());
    }
}