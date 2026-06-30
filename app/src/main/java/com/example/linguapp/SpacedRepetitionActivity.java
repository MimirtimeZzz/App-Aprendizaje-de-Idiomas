package com.example.linguapp;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.button.MaterialButton;

public class SpacedRepetitionActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_spaced_repetition);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(R.string.title_repetition);
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        MaterialButton btnStartReview = findViewById(R.id.btnStartReview);
        btnStartReview.setOnClickListener(v ->
                Toast.makeText(this, "Iniciando repaso de las 2 palabras pendientes de hoy...", Toast.LENGTH_SHORT).show());
    }

    @Override
    public boolean onCreateOptionsMenu(@NonNull Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            onBackPressed();
            return true;
        }
        if (NavigationHelper.handleMenuNavigation(this, item)) {
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
