package com.example.personalizatortekstu;

import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    private ImageView bgImage;
    private TextView tvText;
    private SwitchCompat switchNight;

    private final int[] images = {R.drawable.tlo1, R.drawable.tlo2, R.drawable.tlo3};
    private final int[] colors = {R.color.text_color, R.color.text_opt2, R.color.text_opt3};
    private String[] texts;

    private int imageIndex = 0;
    private int textIndex = 0;
    private int colorIndex = 0;

    private SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bgImage = findViewById(R.id.bgImage);
        tvText = findViewById(R.id.tvText);
        switchNight = findViewById(R.id.switchNight);
        Button btnChangeText = findViewById(R.id.btnChangeText);
        Button btnChangeColor = findViewById(R.id.btnChangeColor);
        Button btnChangeBg = findViewById(R.id.btnChangeBg);

        texts = getResources().getStringArray(R.array.texts);

        prefs = getSharedPreferences("ustawienia", MODE_PRIVATE);
        colorIndex = prefs.getInt("colorIndex", 0);

        if (savedInstanceState != null) {
            imageIndex = savedInstanceState.getInt("imageIndex", 0);
            textIndex = savedInstanceState.getInt("textIndex", 0);
        }

        bgImage.setImageResource(images[imageIndex]);
        tvText.setText(texts[textIndex]);
        tvText.setTextColor(ContextCompat.getColor(this, colors[colorIndex]));

        int nightFlag = getResources().getConfiguration().uiMode
                & Configuration.UI_MODE_NIGHT_MASK;
        switchNight.setChecked(nightFlag == Configuration.UI_MODE_NIGHT_YES);

        btnChangeText.setOnClickListener(v -> {
            textIndex = (textIndex + 1) % texts.length;
            tvText.setText(texts[textIndex]);
        });

        btnChangeColor.setOnClickListener(v -> {
            colorIndex = (colorIndex + 1) % colors.length;
            tvText.setTextColor(ContextCompat.getColor(this, colors[colorIndex]));
            prefs.edit().putInt("colorIndex", colorIndex).apply();
        });

        btnChangeBg.setOnClickListener(v -> {
            imageIndex = (imageIndex + 1) % images.length;
            bgImage.setImageResource(images[imageIndex]);
        });

        switchNight.setOnCheckedChangeListener((buttonView, isChecked) ->
                AppCompatDelegate.setDefaultNightMode(isChecked
                        ? AppCompatDelegate.MODE_NIGHT_YES
                        : AppCompatDelegate.MODE_NIGHT_NO));
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("imageIndex", imageIndex);
        outState.putInt("textIndex", textIndex);
    }
}
