package com.example.reto_android.model;

public class HistoryItem {
    private String mealTitle;
    private String recommendationDate;

    public HistoryItem() {}

    public HistoryItem(String mealTitle, String recommendationDate) {
        this.mealTitle = mealTitle;
        this.recommendationDate = recommendationDate;
    }

    public String getMealTitle() {
        return mealTitle;
    }

    public void setMealTitle(String mealTitle) {
        this.mealTitle = mealTitle;
    }

    public String getRecommendationDate() {
        return recommendationDate;
    }

    public void setRecommendationDate(String recommendationDate) {
        this.recommendationDate = recommendationDate;
    }
}
