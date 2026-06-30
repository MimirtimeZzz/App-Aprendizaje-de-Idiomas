package com.example.linguapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(R.string.title_home);
        }

        Button btnFlashcards = findViewById(R.id.btnFlashcards);
        Button btnListening = findViewById(R.id.btnListening);
        Button btnRepetition = findViewById(R.id.btnRepetition);
        Button btnProgress = findViewById(R.id.btnProgress);
        Button btnDifficulty = findViewById(R.id.btnDifficulty);
        Button btnStats = findViewById(R.id.btnStats);

        btnFlashcards.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, FlashcardsActivity.class)));

        btnListening.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, ListeningActivity.class)));

        btnRepetition.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, SpacedRepetitionActivity.class)));

        btnProgress.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, ProgressActivity.class)));

        btnDifficulty.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, DifficultyActivity.class)));

        btnStats.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, StatsActivity.class)));
    }

    @Override
    public boolean onCreateOptionsMenu(@NonNull Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (NavigationHelper.handleMenuNavigation(this, item)) {
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
