package com.passwordgenerator;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.security.SecureRandom;

public class MainActivity extends AppCompatActivity {

    private EditText passwordOutput;
    private SeekBar lengthSeekBar;
    private TextView lengthValue;
    private CheckBox includeUppercase;
    private CheckBox includeLowercase;
    private CheckBox includeNumbers;
    private CheckBox includeSymbols;
    private Button generateButton;
    private Button copyButton;

    private static final String LOWERCASE = "abcdefghijklmnopqrstuvwxyz";
    private static final String UPPERCASE = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String NUMBERS = "0123456789";
    private static final String SYMBOLS = "!@#$%^&*()_+-=[]{}|;:,.<>?";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        passwordOutput = findViewById(R.id.passwordOutput);
        lengthSeekBar = findViewById(R.id.lengthSeekBar);
        lengthValue = findViewById(R.id.lengthValue);
        includeUppercase = findViewById(R.id.includeUppercase);
        includeLowercase = findViewById(R.id.includeLowercase);
        includeNumbers = findViewById(R.id.includeNumbers);
        includeSymbols = findViewById(R.id.includeSymbols);
        generateButton = findViewById(R.id.generateButton);
        copyButton = findViewById(R.id.copyButton);

        // Set default values
        includeLowercase.setChecked(true);
        includeUppercase.setChecked(true);
        includeNumbers.setChecked(true);
        lengthSeekBar.setProgress(12);
        lengthValue.setText("12");

        // SeekBar listener
        lengthSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (progress < 4) {
                    progress = 4;
                    seekBar.setProgress(progress);
                }
                lengthValue.setText(String.valueOf(progress));
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        // Generate button listener
        generateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                generatePassword();
            }
        });

        // Copy button listener
        copyButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyToClipboard();
            }
        });

        // Generate initial password
        generatePassword();
    }

    private void generatePassword() {
        int length = lengthSeekBar.getProgress();
        StringBuilder characterSet = new StringBuilder();

        // Build character set based on selected options
        if (includeLowercase.isChecked()) {
            characterSet.append(LOWERCASE);
        }
        if (includeUppercase.isChecked()) {
            characterSet.append(UPPERCASE);
        }
        if (includeNumbers.isChecked()) {
            characterSet.append(NUMBERS);
        }
        if (includeSymbols.isChecked()) {
            characterSet.append(SYMBOLS);
        }

        // Check if at least one option is selected
        if (characterSet.length() == 0) {
            Toast.makeText(this, "Please select at least one character type!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Generate password
        SecureRandom random = new SecureRandom();
        StringBuilder password = new StringBuilder(length);

        for (int i = 0; i < length; i++) {
            int randomIndex = random.nextInt(characterSet.length());
            password.append(characterSet.charAt(randomIndex));
        }

        passwordOutput.setText(password.toString());
    }

    private void copyToClipboard() {
        String password = passwordOutput.getText().toString();
        
        if (password.isEmpty()) {
            Toast.makeText(this, "No password to copy!", Toast.LENGTH_SHORT).show();
            return;
        }

        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("Generated Password", password);
        clipboard.setPrimaryClip(clip);

        Toast.makeText(this, "Password copied to clipboard!", Toast.LENGTH_SHORT).show();
    }
}
