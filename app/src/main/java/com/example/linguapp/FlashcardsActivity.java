package com.example.linguapp;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class FlashcardsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_flashcards);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(R.string.title_flashcards);
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        RecyclerView recyclerView = findViewById(R.id.recyclerFlashcards);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setHasFixedSize(true);

        List<Flashcard> sampleData = buildSampleFlashcards();
        FlashcardAdapter adapter = new FlashcardAdapter(sampleData);
        recyclerView.setAdapter(adapter);
    }

    /**
     * Datos de ejemplo en memoria. No hay conexión a base de datos:
     * esta lista solo demuestra el funcionamiento del RecyclerView.
     */
    private List<Flashcard> buildSampleFlashcards() {
        List<Flashcard> list = new ArrayList<>();
        list.add(new Flashcard("House", "Casa", "Sustantivos", Flashcard.DIFFICULTY_EASY));
        list.add(new Flashcard("Run", "Correr", "Verbos", Flashcard.DIFFICULTY_EASY));
        list.add(new Flashcard("Beautiful", "Hermoso/a", "Adjetivos", Flashcard.DIFFICULTY_MEDIUM));
        list.add(new Flashcard("Although", "Aunque", "Conectores", Flashcard.DIFFICULTY_HARD));
        list.add(new Flashcard("Refrigerator", "Refrigerador", "Sustantivos", Flashcard.DIFFICULTY_MEDIUM));
        list.add(new Flashcard("Achieve", "Lograr", "Verbos", Flashcard.DIFFICULTY_HARD));
        list.add(new Flashcard("Friendly", "Amigable", "Adjetivos", Flashcard.DIFFICULTY_EASY));
        list.add(new Flashcard("Nevertheless", "Sin embargo", "Conectores", Flashcard.DIFFICULTY_HARD));
        return list;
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
