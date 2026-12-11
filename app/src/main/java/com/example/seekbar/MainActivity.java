package com.example.seekbar;

import android.os.Bundle;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    String[] phrases = {"Dzień dobry", "Buenos dias", "Good morning"};
    Button button;
    TextView size;
    TextView phrase;
    int currentPhrase = 0;
    SeekBar seek;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        button = findViewById(R.id.button);
        size = findViewById(R.id.textView2);
        phrase = findViewById(R.id.textView3);
        seek = findViewById(R.id.seekBar);
        seek.setOnSeekBarChangeListener(
                new SeekBar.OnSeekBarChangeListener() {
                    @Override
                    public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
                         String text = "Rozmiar: " + i;
                         size.setText(text);
                         phrase.setTextSize(i);
                    }

                    @Override
                    public void onStartTrackingTouch(SeekBar seekBar) {

                    }

                    @Override
                    public void onStopTrackingTouch(SeekBar seekBar) {

                    }
                }
        );
        button.setOnClickListener(view -> {
            if (currentPhrase < 2){
                currentPhrase++;
            }
            else{
                currentPhrase = 0;
            }
            phrase.setText(phrases[currentPhrase]);
        });
    }
}