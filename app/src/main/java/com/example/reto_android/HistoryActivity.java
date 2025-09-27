package com.example.reto_android;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.reto_android.adapter.HistoryAdapter;
import com.example.reto_android.model.HistoryItem;
import com.example.reto_android.utils.HistoryManager;
import com.google.android.material.button.MaterialButton;
import android.widget.TextView;
import java.util.List;

public class HistoryActivity extends AppCompatActivity {

    private RecyclerView recyclerViewHistory;
    private TextView tvEmptyHistory;
    private MaterialButton btnBack;
    private HistoryAdapter historyAdapter;
    private HistoryManager historyManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        initViews();
        initHistoryManager();
        setupRecyclerView();
        loadHistory();
        setupClickListeners();
    }

    private void initViews() {
        recyclerViewHistory = findViewById(R.id.recyclerViewHistory);
        tvEmptyHistory = findViewById(R.id.tvEmptyHistory);
        btnBack = findViewById(R.id.btnBack);
    }

    private void initHistoryManager() {
        historyManager = new HistoryManager(this);
    }

    private void setupRecyclerView() {
        recyclerViewHistory.setLayoutManager(new LinearLayoutManager(this));
    }

    private void loadHistory() {
        List<HistoryItem> historyList = historyManager.getHistory();

        if (historyList.isEmpty()) {
            // Mostrar mensaje de historial vacío
            recyclerViewHistory.setVisibility(View.GONE);
            tvEmptyHistory.setVisibility(View.VISIBLE);
        } else {
            // Mostrar historial
            recyclerViewHistory.setVisibility(View.VISIBLE);
            tvEmptyHistory.setVisibility(View.GONE);

            historyAdapter = new HistoryAdapter(historyList);
            recyclerViewHistory.setAdapter(historyAdapter);
        }
    }

    private void setupClickListeners() {
        btnBack.setOnClickListener(v -> finish());
    }
}
