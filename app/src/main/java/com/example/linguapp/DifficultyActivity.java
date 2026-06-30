package com.example.linguapp;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.button.MaterialButton;

public class DifficultyActivity extends AppCompatActivity {

    private RadioGroup radioGroupDifficulty;
    private SeekBar seekBarWordsPerDay;
    private TextView tvWordsPerDayValue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_difficulty);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(R.string.title_difficulty);
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        radioGroupDifficulty = findViewById(R.id.radioGroupDifficulty);
        seekBarWordsPerDay = findViewById(R.id.seekBarWordsPerDay);
        tvWordsPerDayValue = findViewById(R.id.tvWordsPerDayValue);
        MaterialButton btnSave = findViewById(R.id.btnSaveDifficulty);

        seekBarWordsPerDay.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                int words = Math.max(progress, seekBarWordsPerDay.getMin());
                tvWordsPerDayValue.setText(words + " palabras");
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });

        btnSave.setOnClickListener(v -> {
            String level = getSelectedLevelName();
            int words = seekBarWordsPerDay.getProgress();
            Toast.makeText(this,
                    "Ajustes guardados: " + level + " · " + words + " palabras/día",
                    Toast.LENGTH_LONG).show();
        });
    }

    private String getSelectedLevelName() {
        int checkedId = radioGroupDifficulty.getCheckedRadioButtonId();
        if (checkedId == R.id.radioIntermediate) {
            return getString(R.string.level_intermediate);
        } else if (checkedId == R.id.radioAdvanced) {
            return getString(R.string.level_advanced);
        }
        return getString(R.string.level_beginner);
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
