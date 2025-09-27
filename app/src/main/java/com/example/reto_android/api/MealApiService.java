package com.example.reto_android.api;

import com.example.reto_android.model.MealResponse;
import retrofit2.Call;
import retrofit2.http.GET;

public interface MealApiService {
    // Endpoint para obtener una comida aleatoria
    @GET("random.php")
    Call<MealResponse> getRandomMeal();
}
