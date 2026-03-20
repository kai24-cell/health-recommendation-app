package com.example.demo.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Arrays;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.assertj.core.api.Assertions.assertThat;

//2026.03.17 add test code but not run because of other file...  I have to run after all file is completed.
@ExtendWith(MockitoExtension.class)
class UserServiceTest {
    private UserService userService;

    @BeforeEach
    public void setUp() {
        userService = new UserService();
    }

    @Nested
    class AllergyTest {
        @Test
        @DisplayName("it is allergy test. If no allergy, return true")
        void testHaveNoAllergy() {
            // if complete allergy arugorithm, add test case here
            Map<String, Object> userProfileHashMap = new HashMap<>();
            Map<String, Object> productHashMap = new HashMap<>();

            // input way下矢印
            productHashMap.put("name", "Product A");
            productHashMap.put("ingredients", Arrays.asList("水", "グリセリン"));

            List<Map<String, Object>> allProductsList = Arrays.asList(productHashMap);
            List<Map<String, Object>> actualList = userService.getRecommendations(userProfileHashMap, allProductsList);

            // output way↓
            assertThat(actualList).containsExactly(productHashMap); // it is expected 1 because of no allergy match
        }

        @Test
        @DisplayName("it is allergy test. If have allergy, return 0")
        void testHaveAllergy() {
            // ... existing test code ...
            Map<String, Object> userProfileHashMap = new HashMap<>();
            userProfileHashMap.put("allergies", "卵");

            Map<String, Object> productHashMap = new HashMap<>();
            productHashMap.put("name", "卵入り乳液");
            productHashMap.put("ingredients", Arrays.asList("水", "卵", "エタノール"));

            List<Map<String, Object>> allProductsList = Arrays.asList(productHashMap);
            List<Map<String, Object>> actualList = userService.getRecommendations(userProfileHashMap, allProductsList);

            assertThat(actualList).isEmpty(); // it is expected 0 because of allergy match
        }

        @Test
        @DisplayName("If allergies is null, it should not filter anything")
        void testNullAllergies() {
            Map<String, Object> userProfile = new HashMap<>();
            userProfile.put("allergies", null);

            Map<String, Object> product = new HashMap<>();
            product.put("name", "Product A");
            product.put("ingredients", Arrays.asList("水", "グリセリン"));

            List<Map<String, Object>> allProducts = Arrays.asList(product);
            List<Map<String, Object>> actual = userService.getRecommendations(userProfile, allProducts);

            assertThat(actual).containsExactly(product);
        }

    }

    @Nested
    @DisplayName("it is budget test")
    class BudgetTest {
        @Test
        @DisplayName("it is budget test. If price is within budget, return true")
        void testWithinBudget() {
            // if complete budget arugorithm, add test case here
            int budget = 5000;
            int price = 4000;
            int replacementIntervalMonths = 1;

            Map<String, Object> userProfileHashMap = new HashMap<>();
            userProfileHashMap.put("monthlyBudget", budget);
            Map<String, Object> productHashMap = new HashMap<>();
            productHashMap.put("name", "Product A");
            productHashMap.put("price", price);
            productHashMap.put("replacementIntervalMonths", replacementIntervalMonths);
            List<Map<String, Object>> allProductsList = Arrays.asList(productHashMap);
            List<Map<String, Object>> actualList = userService.getRecommendations(userProfileHashMap, allProductsList);

            assertThat(actualList).containsExactly(productHashMap);

        }

        @Test
        @DisplayName("it is budget test. If price is over budget, return false")
        void testOverBudget() {
            int budget = 3000;
            int over_price = 5000;
            int replacementIntervalMonths = 1;

            Map<String, Object> userProfile = new HashMap<>();
            userProfile.put("monthlyBudget", budget);

            Map<String, Object> product = new HashMap<>();
            product.put("name", "product C");
            product.put("price", over_price);
            product.put("replacementIntervalMonths", replacementIntervalMonths);

            List<Map<String, Object>> allProducts = Arrays.asList(product);

            List<Map<String, Object>> actual = userService.getRecommendations(userProfile, allProducts);

            assertThat(actual).isEmpty();// it is expected 0 because of over budget
        }

        @Test
        @DisplayName("If budget is missing, it should not filter by budget (Budget = INF)")
        void testMissingBudget() {
            Map<String, Object> userProfile = new HashMap<>(); // No budget set

            Map<String, Object> product = new HashMap<>();
            product.put("name", "Expensive Product");
            product.put("price", 10000);

            List<Map<String, Object>> allProducts = Arrays.asList(product);
            List<Map<String, Object>> actual = userService.getRecommendations(userProfile, allProducts);

            assertThat(actual).containsExactly(product);
        }

        @Test
        @DisplayName("If product price is missing, it should be included")
        void testMissingProductPrice() {
            Map<String, Object> userProfile = new HashMap<>();
            userProfile.put("monthlyBudget", 1000);

            Map<String, Object> product = new HashMap<>();
            product.put("name", "Price Unknown Product");
            product.put("price", null);

            List<Map<String, Object>> allProducts = Arrays.asList(product);
            List<Map<String, Object>> actual = userService.getRecommendations(userProfile, allProducts);

            assertThat(actual).containsExactly(product);
        }
    }

}
