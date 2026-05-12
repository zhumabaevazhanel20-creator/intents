package com.example.intents;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText etName;
    private TextView tvResult;

    // Регистрация лаунчера для получения результата от SecondActivity
    private final ActivityResultLauncher<Intent> secondActivityLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            this::handleSecondActivityResult
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.et_name);
        tvResult = findViewById(R.id.tv_result);
        Button btnOpenSecond = findViewById(R.id.btn_open_second);

        // Пункт 1: Открываем SecondActivity с передачей имени
        btnOpenSecond.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            String name = etName.getText().toString().trim();
            if (name.isEmpty()) {
                name = "Гость";
            }
            intent.putExtra("USER_NAME", name);
            secondActivityLauncher.launch(intent);
        });
    }

    // Пункт 3: Обработка результата от SecondActivity
    private void handleSecondActivityResult(ActivityResult result) {
        if (result.getResultCode() == RESULT_OK && result.getData() != null) {
            Intent data = result.getData();
            long timestamp = data.getLongExtra("SELECTED_DATE", -1);

            if (timestamp != -1) {
                SimpleDateFormat sdf = new SimpleDateFormat(
                        "dd.MM.yyyy HH:mm:ss", Locale.getDefault());
                String dateString = sdf.format(new Date(timestamp));
                tvResult.setText("Выбранная дата: " + dateString);
                Toast.makeText(this, "Дата получена: " + dateString, Toast.LENGTH_LONG).show();
            }
        }
    }
}