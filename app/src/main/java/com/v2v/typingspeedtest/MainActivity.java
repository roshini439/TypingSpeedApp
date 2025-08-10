package com.v2v.typingspeedtest;



import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    TextView tvSentence, tvResult;
    EditText etInput;
    Button btnStart;

    String[] sentences = {
            "The quick brown fox jumps over the lazy dog.",
            "Typing fast is a useful skill for programmers.",
            "Android Studio makes building apps easier.",
            "Practice makes perfect when learning to type.",
            "Java is a versatile programming language."
    };

    long startTime = 0;
    String currentSentence = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvSentence = findViewById(R.id.tvSentence);
        etInput = findViewById(R.id.etInput);
        btnStart = findViewById(R.id.btnStart);
        tvResult = findViewById(R.id.tvResult);

        btnStart.setOnClickListener(v -> startTest());
    }

    private void startTest() {
        Random random = new Random();
        currentSentence = sentences[random.nextInt(sentences.length)];
        tvSentence.setText(currentSentence);

        etInput.setEnabled(true);
        etInput.setText("");
        tvResult.setText("");
        etInput.requestFocus();

        startTime = SystemClock.elapsedRealtime();

        btnStart.setText("Submit");
        btnStart.setOnClickListener(v -> endTest());
    }

    private void endTest() {
        long endTime = SystemClock.elapsedRealtime();
        double timeTakenSec = (endTime - startTime) / 1000.0;

        String typedText = etInput.getText().toString().trim();
        etInput.setEnabled(false);

        int wordCount = typedText.split("\\s+").length;
        double wpm = (wordCount / timeTakenSec) * 60;

        int correctChars = 0;
        int minLength = Math.min(typedText.length(), currentSentence.length());
        for (int i = 0; i < minLength; i++) {
            if (typedText.charAt(i) == currentSentence.charAt(i)) {
                correctChars++;
            }
        }
        double accuracy = ((double) correctChars / currentSentence.length()) * 100;

        tvResult.setText(String.format("Time: %.2f sec\nWPM: %.2f\nAccuracy: %.2f%%", timeTakenSec, wpm, accuracy));

        btnStart.setText("Start Test");
        btnStart.setOnClickListener(v -> startTest());
    }
}
