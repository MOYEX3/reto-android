package com.example.reto_android.repository;

import com.example.reto_android.api.ApiClient;
import com.example.reto_android.api.MealApiService;
import com.example.reto_android.model.Meal;
import com.example.reto_android.model.MealResponse;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MealRepository {
    private MealApiService apiService;

    public MealRepository() {
        this.apiService = ApiClient.getMealApiService();
    }

    public interface MealCallback {
        void onSuccess(Meal meal);
        void onError(String error);
    }

    public void getRandomMeal(MealCallback callback) {
        Call<MealResponse> call = apiService.getRandomMeal();
        call.enqueue(new Callback<MealResponse>() {
            @Override
            public void onResponse(Call<MealResponse> call, Response<MealResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    MealResponse mealResponse = response.body();
                    if (mealResponse.getMeals() != null && !mealResponse.getMeals().isEmpty()) {
                        callback.onSuccess(mealResponse.getMeals().get(0));
                    } else {
                        callback.onError("No se encontró ninguna receta");
                    }
                } else {
                    callback.onError("Error al obtener la receta: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<MealResponse> call, Throwable t) {
                callback.onError("Error de conexión: " + t.getMessage());
            }
        });
    }
}
