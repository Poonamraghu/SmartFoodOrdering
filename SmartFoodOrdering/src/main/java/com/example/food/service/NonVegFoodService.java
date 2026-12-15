package com.example.food.service;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import java.util.LinkedHashMap;
import java.util.Map;

@Component("nonVegFoodService")
@Lazy
public class NonVegFoodService implements FoodService {

    public NonVegFoodService() {
        System.out.println("NonVegFoodService bean initialized lazily.");
    }

    @Override
    public Map<String, Object> getFoodDetails() {
        Map<String, Object> food = new LinkedHashMap<>();
        food.put("foodType", "Non-Vegetarian");
        food.put("foodName", "Chicken Tikka Masala");
        food.put("price", 280);
        food.put("availability", "Available");
        return food;
    }
}
