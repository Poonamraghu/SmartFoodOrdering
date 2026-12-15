package com.example.food.controller;

import com.example.food.service.FoodRecommendationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/food")
public class FoodController {

    private final FoodRecommendationService recommendationService;

    @Autowired
    public FoodController(FoodRecommendationService recommendationService) {
        this.recommendationService = recommendationService;
    }

    @GetMapping("/default")
    public Map<String, Object> getDefaultFood() {
        return recommendationService.getDefaultFood();
    }

    @GetMapping("/veg")
    public Map<String, Object> getVegFood() {
        return recommendationService.getVegFood();
    }

    @GetMapping("/nonveg")
    public Map<String, Object> getNonVegFood() {
        return recommendationService.getNonVegFood();
    }

    @GetMapping("/recommendation")
    public Map<String, Object> getRecommendedFood() {
        return recommendationService.getRecommendedFood();
    }
}
