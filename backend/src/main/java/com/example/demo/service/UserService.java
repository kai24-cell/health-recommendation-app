package com.example.demo.service;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class UserService {

    /**
     * ユーザー属性に基づいて製品をフィルタリングし、推奨リストを返します。
     * @param userProfile ユーザー情報（肌質、アレルギー、予算など）
     * @param allProducts 全製品データ
     * @return フィルタリング後の製品リスト
     */
    public List<Map<String, Object>> getRecommendations(Map<String, Object> userProfile, List<Map<String, Object>> allProducts) {
        String allergies = (String) userProfile.getOrDefault("allergies", "");
        Integer monthlyBudget = (Integer) userProfile.getOrDefault("monthlyBudget", Integer.MAX_VALUE);

        return allProducts.stream()
                .filter(product -> !hasAllergy(product, allergies))
                .filter(product -> isWithinBudget(product, monthlyBudget))
                .collect(Collectors.toList());
    }

    /**
     * 製品にアレルギー成分が含まれているか判定します。
     */
    private boolean hasAllergy(Map<String, Object> product, String allergies) {
        if (allergies == null || allergies.isEmpty()) return false;
        
        @SuppressWarnings("unchecked")
        List<String> ingredients = (List<String>) product.get("ingredients");
        if (ingredients == null) return false;

        String[] allergyArray = allergies.split(",");
        for (String allergy : allergyArray) {
            String target = allergy.trim();
            if (ingredients.contains(target)) {
                return true;
            }
        }
        return false;
    }

    /**
     * 製品の月額コストが、ユーザーの予算内か判定します。
     */
    private boolean isWithinBudget(Map<String, Object> product, Integer monthlyBudget) {
        Integer price = (Integer) product.get("price");
        Integer interval = (Integer) product.getOrDefault("replacementIntervalMonths", 1);
        
        if (price == null) return true;
        
        int monthlyCost = price / (interval > 0 ? interval : 1);
        return monthlyCost <= monthlyBudget;
    }
}