package com.example.reto_android;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;
import com.example.reto_android.model.Meal;
import com.example.reto_android.repository.MealRepository;
import com.example.reto_android.utils.HistoryManager;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

public class MainActivity extends AppCompatActivity {

    private MaterialButton btnGetRecommendation;
    private MaterialButton btnAnotherRecommendation;
    private MaterialButton btnHistory;
    private MaterialCardView cardRecipe;
    private ImageView imgMeal;
    private TextView tvMealName;
    private TextView tvMealDetails;
    private TextView tvInstructions;
    private ProgressBar progressBar;
    private TextView tvError;

    private MealRepository mealRepository;
    private HistoryManager historyManager;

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

        initViews();
        initRepository();
        initHistoryManager();
        setupClickListeners();
    }

    private void initViews() {
        btnGetRecommendation = findViewById(R.id.btnGetRecommendation);
        btnAnotherRecommendation = findViewById(R.id.btnAnotherRecommendation);
        btnHistory = findViewById(R.id.btnHistory);
        cardRecipe = findViewById(R.id.cardRecipe);
        imgMeal = findViewById(R.id.imgMeal);
        tvMealName = findViewById(R.id.tvMealName);
        tvMealDetails = findViewById(R.id.tvMealDetails);
        tvInstructions = findViewById(R.id.tvInstructions);
        progressBar = findViewById(R.id.progressBar);
        tvError = findViewById(R.id.tvError);
    }

    private void initRepository() {
        mealRepository = new MealRepository();
    }

    private void initHistoryManager() {
        historyManager = new HistoryManager(this);
    }

    private void setupClickListeners() {
        btnGetRecommendation.setOnClickListener(v -> getRandomMeal());
        btnAnotherRecommendation.setOnClickListener(v -> getRandomMeal());
        btnHistory.setOnClickListener(v -> openHistoryActivity());
    }

    private void openHistoryActivity() {
        Intent intent = new Intent(this, HistoryActivity.class);
        startActivity(intent);
    }

    private void getRandomMeal() {
        showLoading();
        hideError();
        hideRecipe();

        mealRepository.getRandomMeal(new MealRepository.MealCallback() {
            @Override
            public void onSuccess(Meal meal) {
                runOnUiThread(() -> {
                    hideLoading();
                    displayMeal(meal);
                });
            }

            @Override
            public void onError(String error) {
                runOnUiThread(() -> {
                    hideLoading();
                    showError(error);
                });
            }
        });
    }

    private void displayMeal(Meal meal) {
        // Mostrar nombre del platillo
        tvMealName.setText(meal.getName());

        // Mostrar categoría y área
        String details = "";
        if (meal.getCategory() != null && !meal.getCategory().isEmpty()) {
            details += meal.getCategory();
        }
        if (meal.getArea() != null && !meal.getArea().isEmpty()) {
            if (!details.isEmpty()) details += " • ";
            details += meal.getArea();
        }
        tvMealDetails.setText(details);

        // Mostrar instrucciones
        tvInstructions.setText(meal.getInstructions());

        // Cargar imagen usando Glide
        if (meal.getImageUrl() != null && !meal.getImageUrl().isEmpty()) {
            Glide.with(this)
                    .load(meal.getImageUrl())
                    .placeholder(android.R.color.darker_gray)
                    .error(android.R.color.darker_gray)
                    .into(imgMeal);
        }

        // Guardar en historial
        if (meal.getName() != null && !meal.getName().isEmpty()) {
            historyManager.addToHistory(meal.getName());
        }

        showRecipe();
    }

    private void showLoading() {
        progressBar.setVisibility(View.VISIBLE);
        btnGetRecommendation.setEnabled(false);
        btnAnotherRecommendation.setEnabled(false);
    }

    private void hideLoading() {
        progressBar.setVisibility(View.GONE);
        btnGetRecommendation.setEnabled(true);
        btnAnotherRecommendation.setEnabled(true);
    }

    private void showRecipe() {
        cardRecipe.setVisibility(View.VISIBLE);
        btnAnotherRecommendation.setVisibility(View.VISIBLE);
    }

    private void hideRecipe() {
        cardRecipe.setVisibility(View.GONE);
        btnAnotherRecommendation.setVisibility(View.GONE);
    }

    private void showError(String error) {
        tvError.setText("Error: " + error);
        tvError.setVisibility(View.VISIBLE);
    }

    private void hideError() {
        tvError.setVisibility(View.GONE);
    }
}