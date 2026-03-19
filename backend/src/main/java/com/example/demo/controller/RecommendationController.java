package com.example.demo.controller;

import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.UserProfileDto;
import com.example.demo.service.AiAnalysisService;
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
    private final AiAnalysisService aiAnalysisService;

    public RecommendationController(ProductImportService productImportService, UserService userService,
            AiAnalysisService aiAnalysisService) {
        this.productImportService = productImportService;
        this.userService = userService;
        this.aiAnalysisService = aiAnalysisService;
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

    @PostMapping("/reason")
    public Map<String, String> getAiReason(@RequestBody Map<String, Object> requestData) {
        String itemName = (String) requestData.get("itemName");
        String skinType = (String) requestData.get("skinType");
        int moistureLevel = (int) requestData.get("moistureLevel");

        String reason = aiAnalysisService.getRecommendationReason(itemName, skinType, moistureLevel);

        Map<String, String> response = new HashMap<>();
        response.put("reason", reason);

        return response;
        // AI output send frontend(detail.html)
    }

}