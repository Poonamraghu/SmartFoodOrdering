package com.example.food.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import java.util.LinkedHashMap;
import java.util.Map;

@Component
public class FoodRecommendationService {

    private final FoodService defaultFoodService;
    private final FoodService vegFoodService;
    private final FoodService nonVegFoodService;

    @Autowired
    public FoodRecommendationService(
            FoodService defaultFoodService,
            @Qualifier("vegFoodService") FoodService vegFoodService,
            @Qualifier("nonVegFoodService") @Lazy FoodService nonVegFoodService) {
        this.defaultFoodService = defaultFoodService;
        this.vegFoodService = vegFoodService;
        this.nonVegFoodService = nonVegFoodService;
    }

    public Map<String, Object> getDefaultFood() {
        return defaultFoodService.getFoodDetails();
    }

    public Map<String, Object> getVegFood() {
        return vegFoodService.getFoodDetails();
    }

    public Map<String, Object> getNonVegFood() {
        return nonVegFoodService.getFoodDetails();
    }

    public Map<String, Object> getRecommendedFood() {
        Map<String, Object> recommendation = new LinkedHashMap<>(vegFoodService.getFoodDetails());
        recommendation.put("recommendationNote", "Chef's Special Recommendation");
        return recommendation;
    }
}
