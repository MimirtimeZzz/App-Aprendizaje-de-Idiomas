package com.example.linguapp;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class ProgressActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_progress);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(R.string.title_progress);
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // Los valores de progreso (porcentaje, racha, palabras totales) son datos
        // de ejemplo definidos en el XML; aquí se actualizarían dinámicamente
        // una vez exista la conexión a base de datos.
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
