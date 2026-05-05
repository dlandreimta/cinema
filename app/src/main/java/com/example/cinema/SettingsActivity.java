package com.example.cinema;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

public class SettingsActivity extends AppCompatActivity {

    private EditText etUsername;
    private Switch swDarkMode;
    private SharedPreferences sharedPreferences;
    private static final String PREFS_NAME = "CinemaPrefs";
    private static final String KEY_USERNAME = "username";
    private static final String KEY_DARK_MODE = "darkMode";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        etUsername = findViewById(R.id.etUsername);
        swDarkMode = findViewById(R.id.swDarkMode);
        sharedPreferences = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);

        // Load saved preferences
        String savedUsername = sharedPreferences.getString(KEY_USERNAME, "");
        boolean isDarkMode = sharedPreferences.getBoolean(KEY_DARK_MODE, false);

        etUsername.setText(savedUsername);
        swDarkMode.setChecked(isDarkMode);

        findViewById(R.id.btnSaveSettings).setOnClickListener(v -> saveSettings());
    }

    private void saveSettings() {
        String username = etUsername.getText().toString().trim();
        boolean isDarkMode = swDarkMode.isChecked();

        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString(KEY_USERNAME, username);
        editor.putBoolean(KEY_DARK_MODE, isDarkMode);
        editor.apply();

        // Apply dark mode immediately
        if (isDarkMode) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        }

        Toast.makeText(this, getString(R.string.settings_saved), Toast.LENGTH_SHORT).show();
        finish();
    }
}
