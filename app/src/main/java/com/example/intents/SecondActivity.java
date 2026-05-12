package com.example.intents;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.TextView;
import android.widget.TimePicker;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;

public class SecondActivity extends AppCompatActivity {

    private TextView tvGreeting;
    private DatePicker datePicker;
    private TimePicker timePicker;
    private Button btnOk;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        tvGreeting = findViewById(R.id.tv_greeting);
        datePicker = findViewById(R.id.datePicker);
        timePicker = findViewById(R.id.timePicker);
        btnOk = findViewById(R.id.btn_ok);

        // Пункт 1: Получаем имя из Intent
        String userName = getIntent().getStringExtra("USER_NAME");
        if (userName == null) userName = "Гость";
        tvGreeting.setText("Привет, " + userName + "!");

        // Устанавливаем TimePicker в 24-часовой формат
        timePicker.setIs24HourView(true);

        // Пункт 2: При нажатии OK возвращаем дату в MainActivity
        btnOk.setOnClickListener(v -> {
            Intent resultIntent = new Intent();

            // Получаем выбранную дату из DatePicker
            int day = datePicker.getDayOfMonth();
            int month = datePicker.getMonth();
            int year = datePicker.getYear();

            // Получаем выбранное время из TimePicker
            int hour, minute;
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                hour = timePicker.getHour();
                minute = timePicker.getMinute();
            } else {
                hour = timePicker.getCurrentHour();
                minute = timePicker.getCurrentMinute();
            }

            // Создаём Calendar и устанавливаем выбранные дату и время
            Calendar calendar = Calendar.getInstance();
            calendar.set(year, month, day, hour, minute);

            // Получаем количество миллисекунд с 1970 года
            long millis = calendar.getTimeInMillis();

            resultIntent.putExtra("SELECTED_DATE", millis);
            setResult(RESULT_OK, resultIntent);
            finish(); // Закрываем SecondActivity и возвращаемся в MainActivity
        });
    }
}