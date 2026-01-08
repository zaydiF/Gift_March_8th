package com.example.second_project;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.second_project.R;

import java.util.ArrayList;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private TextView quoteText;
    private EditText taskInput;
    private ListView tasksListView;
    private ArrayAdapter<String> tasksAdapter;
    private ArrayList<String> tasksList;
    private Random random;

    // Коллекция вдохновляющих цитат для мамы
    private String[] quotes = {
            "Ты - самая лучшая мама на свете! 💕",
            "Спасибо за твою любовь и заботу! 🌸",
            "Мамино сердце - это бесконечность...",
            "Ты делаешь наш дом уютным и счастливым! 🏡",
            "Лучшая мама - это ты! Золотая, родная!",
            "Твоя улыбка делает мир brighter! ✨",
            "Спасибо за все твои мудрые советы!",
            "Ты - мой самый главный человек! ❤️",
            "Мамины руки творят чудеса каждый день!",
            "Ты вдохновляешь меня каждый день! 🌟"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Инициализация элементов
        initViews();
        setupTasksList();
        setupButtons();

        // Показываем случайную цитату при запуске
        showRandomQuote();
    }

    private void initViews() {
        quoteText = findViewById(R.id.quoteText);
        taskInput = findViewById(R.id.taskInput);
        tasksListView = findViewById(R.id.tasksListView);
        random = new Random();
    }

    private void setupTasksList() {
        tasksList = new ArrayList<>();
        // Добавляем несколько примеров дел
        tasksList.add("Выпить утренний кофе ☕");
        tasksList.add("Простить димку ❤\uFE0F");
        tasksList.add("Прогулка в парке 🏞️");

        tasksAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, tasksList);
        tasksListView.setAdapter(tasksAdapter);
    }

    private void setupButtons() {
        // Кнопка смены цитаты
        Button changeQuoteButton = findViewById(R.id.changeQuoteButton);
        changeQuoteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showRandomQuote();
            }
        });

        // Кнопка добавления дела
        Button addTaskButton = findViewById(R.id.addTaskButton);
        addTaskButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addNewTask();
            }
        });

        // Кнопка любви
        Button loveButton = findViewById(R.id.loveButton);
        loveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showLoveMessage();
            }
        });

        // Долгое нажатие на список дел для удаления
        tasksListView.setOnItemLongClickListener((parent, view, position, id) -> {
            removeTask(position);
            return true;
        });
    }

    private void showRandomQuote() {
        int randomIndex = random.nextInt(quotes.length);
        quoteText.setText(quotes[randomIndex]);

        // Показываем маленькое уведомление
        Toast.makeText(this, "Новая цитата для тебя! 💫",
                Toast.LENGTH_SHORT).show();
    }

    private void addNewTask() {
        String task = taskInput.getText().toString().trim();
        if (!task.isEmpty()) {
            tasksList.add(task + " 📝");
            tasksAdapter.notifyDataSetChanged();
            taskInput.setText("");

            Toast.makeText(this, "Дело добавлено! ✅",
                    Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Напиши, что нужно сделать 📋",
                    Toast.LENGTH_SHORT).show();
        }
    }

    private void removeTask(int position) {
        String removedTask = tasksList.remove(position);
        tasksAdapter.notifyDataSetChanged();

        Toast.makeText(this, "Дело выполнено! 🎉",
                Toast.LENGTH_SHORT).show();
    }

    private void showLoveMessage() {
        String[] loveMessages = {
                "Я тебя очень люблю! 💖",
                "Ты самая лучшая! 🌸",
                "Обнимаю крепко-крепко! 🤗",
                "Спасибо, что ты у меня есть! 💕",
                "Ты мое солнышко! ☀️"
        };

        int randomIndex = random.nextInt(loveMessages.length);
        Toast.makeText(this, loveMessages[randomIndex],
                Toast.LENGTH_LONG).show();
    }
}