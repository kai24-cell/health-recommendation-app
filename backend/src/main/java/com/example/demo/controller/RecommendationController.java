package com.example.demo.controller;

import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.UserProfileDto;
import com.example.demo.service.ProductImportService;
import com.example.demo.service.UserService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/api/recommendations")
public class RecommendationController {
    private final ProductImportService productImportService;
    private final UserService userService;

    public RecommendationController(ProductImportService productImportService, UserService userService) {
        this.productImportService = productImportService;
        this.userService = userService;
    }

    @PostMapping
    public List<Map<String, Object>> getRecommendations(@RequestBody UserProfileDto userProfile) {

        Map<String, Object> userProfileMap = new HashMap<>();
        userProfileMap.put("allergies", userProfile.getAllergies());
        userProfileMap.put("monthlyBudget", userProfile.getMonthlyBudget());

        String productfilename = "shampoo_db.json";// It need json file at resources/json.
        /*
         * I think the format of json file is like this.
         * [
         * {
         * "name": "A",
         * "ingredients": ["water"],
         * "price": 2000,
         * "replacementIntervalMonths": 1
         * },
         * {
         * "name": "B",
         * "ingredients": ["water"],
         * "price": 2000,
         * "replacementIntervalMonths": 1
         * },
         * {
         * "name": "C",
         * "ingredients": ["water"],
         * "price": 2000,
         * "replacementIntervalMonths": 1
         * }
         * ]
         */

        List<Map<String, Object>> allProducts = productImportService.loadProductsFromJson(productfilename);
        return userService.getRecommendations(userProfileMap, allProducts);
    }

}