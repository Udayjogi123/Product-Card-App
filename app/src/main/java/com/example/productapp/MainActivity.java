package com.example.productapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button addToCartBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        addToCartBtn = findViewById(R.id.addToCartBtn);

        addToCartBtn.setOnClickListener(view ->
                Toast.makeText(MainActivity.this, "Added to cart!", Toast.LENGTH_SHORT).show()
        );
    }
}
