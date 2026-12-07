package com.example.projekt3;

import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    ImageView bgImage;
    TextView tvText;
    Button btnChangeText, btnChangeColor, btnChangeBg;
    SwitchCompat switchNight;

    String[] texts;
    int[] colors;
    int[] backgrounds;
    int[] styles = {
            Typeface.NORMAL,
            Typeface.BOLD,
            Typeface.ITALIC,
            Typeface.BOLD_ITALIC
    };

    int textIndex = 0;
    int colorIndex = 0;
    int bgIndex = 0;
    int styleIndex = 0;

    SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bgImage = findViewById(R.id.bgImage);
        tvText = findViewById(R.id.tvText);
        btnChangeText = findViewById(R.id.btnChangeText);
        btnChangeColor = findViewById(R.id.btnChangeColor);
        btnChangeBg = findViewById(R.id.btnChangeBg);
        switchNight = findViewById(R.id.switchNight);

        texts = getResources().getStringArray(R.array.texts);

        colors = new int[]{
                ContextCompat.getColor(this, R.color.text_color),
                ContextCompat.getColor(this, R.color.text_opt2),
                ContextCompat.getColor(this, R.color.text_opt3)
        };


        backgrounds = new int[]{
                R.drawable.tlo1,
                R.drawable.tlo2,
                R.drawable.tlo3
        };

        prefs = getSharedPreferences("ustawienia", MODE_PRIVATE);
        colorIndex = prefs.getInt("colorIndex", 0);
        boolean nightMode = prefs.getBoolean("nightMode", false);


        tvText.setText(texts[textIndex]);
        tvText.setTextColor(colors[colorIndex]);
        tvText.setTypeface(null, Typeface.NORMAL);
        bgImage.setImageResource(backgrounds[bgIndex]);
        switchNight.setChecked(nightMode);

        btnChangeText.setOnClickListener(v -> {
            textIndex = (textIndex + 1) % texts.length;
            styleIndex = (styleIndex + 1) % styles.length;
            tvText.setText(texts[textIndex]);
            tvText.setTypeface(null, styles[styleIndex]);
        });

        btnChangeColor.setOnClickListener(v -> {
            colorIndex = (colorIndex + 1) % colors.length;
            tvText.setTextColor(colors[colorIndex]);

            SharedPreferences.Editor editor = prefs.edit();
            editor.putInt("colorIndex", colorIndex);
            editor.apply();
        });

        btnChangeBg.setOnClickListener(v -> {
            bgIndex = (bgIndex + 1) % backgrounds.length;
            bgImage.setImageResource(backgrounds[bgIndex]);
        });

        switchNight.setOnCheckedChangeListener((buttonView, isChecked) -> {
            SharedPreferences.Editor editor = prefs.edit();
            editor.putBoolean("nightMode", isChecked);
            editor.apply();

            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
            }
        });
    }
}