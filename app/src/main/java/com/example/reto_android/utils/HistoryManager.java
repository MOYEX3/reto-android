package com.example.reto_android.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.example.reto_android.model.HistoryItem;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class HistoryManager {
    private static final String PREFS_NAME = "meal_history";
    private static final String HISTORY_KEY = "history_list";

    private SharedPreferences sharedPreferences;
    private Gson gson;

    public HistoryManager(Context context) {
        sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        gson = new Gson();
    }

    public void addToHistory(String mealTitle) {
        List<HistoryItem> currentHistory = getHistory();

        // Crear fecha actual formateada
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy - HH:mm", Locale.getDefault());
        String currentDate = dateFormat.format(new Date());

        // Agregar nuevo elemento al inicio de la lista
        HistoryItem newItem = new HistoryItem(mealTitle, currentDate);
        currentHistory.add(0, newItem);

        // Limitar historial a 50 elementos para evitar almacenamiento excesivo
        if (currentHistory.size() > 50) {
            currentHistory = currentHistory.subList(0, 50);
        }

        // Guardar historial actualizado
        saveHistory(currentHistory);
    }

    public List<HistoryItem> getHistory() {
        String historyJson = sharedPreferences.getString(HISTORY_KEY, "[]");
        Type listType = new TypeToken<List<HistoryItem>>(){}.getType();
        List<HistoryItem> history = gson.fromJson(historyJson, listType);
        return history != null ? history : new ArrayList<>();
    }

    private void saveHistory(List<HistoryItem> history) {
        String historyJson = gson.toJson(history);
        sharedPreferences.edit().putString(HISTORY_KEY, historyJson).apply();
    }

    public void clearHistory() {
        sharedPreferences.edit().remove(HISTORY_KEY).apply();
    }
}
