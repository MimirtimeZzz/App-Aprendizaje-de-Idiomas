package com.example.linguapp;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ImageButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.button.MaterialButton;

public class ListeningActivity extends AppCompatActivity {

    private RadioGroup radioGroupOptions;
    private TextView tvFeedback;

    // Respuesta correcta de ejemplo (sin conexión a BD, dato fijo en memoria)
    private static final int CORRECT_OPTION_ID = R.id.optionB; // "Perro"

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_listening);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(R.string.title_listening);
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        ImageButton btnPlayAudio = findViewById(R.id.btnPlayAudio);
        MaterialButton btnCheckAnswer = findViewById(R.id.btnCheckAnswer);
        radioGroupOptions = findViewById(R.id.radioGroupOptions);
        tvFeedback = findViewById(R.id.tvFeedback);

        // Simulación de reproducción de audio (sin archivo de audio real)
        btnPlayAudio.setOnClickListener(v ->
                Toast.makeText(this, "Reproduciendo audio: \"dog\"...", Toast.LENGTH_SHORT).show());

        btnCheckAnswer.setOnClickListener(v -> checkAnswer());
    }

    private void checkAnswer() {
        int selectedId = radioGroupOptions.getCheckedRadioButtonId();
        if (selectedId == -1) {
            tvFeedback.setText("Selecciona una opción antes de comprobar");
            tvFeedback.setTextColor(getResources().getColor(R.color.warning));
            return;
        }

        if (selectedId == CORRECT_OPTION_ID) {
            tvFeedback.setText("¡Correcto! 🎉");
            tvFeedback.setTextColor(getResources().getColor(R.color.success));
        } else {
            tvFeedback.setText("Incorrecto. La respuesta era \"Perro\"");
            tvFeedback.setTextColor(getResources().getColor(R.color.difficulty_hard));
        }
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
