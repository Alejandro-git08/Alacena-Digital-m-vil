package com.example.alacenadigital.activities.home;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.example.alacenadigital.R;
import com.example.alacenadigital.activities.inventario.InventarioActivity;

public class MainActivity extends AppCompatActivity {

    private CardView cardInventario;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cardInventario = findViewById(R.id.cardInventario);

        cardInventario.setOnClickListener(v -> {

            Intent intent = new Intent(
                    MainActivity.this,
                    InventarioActivity.class
            );

            startActivity(intent);

        });

    }
}