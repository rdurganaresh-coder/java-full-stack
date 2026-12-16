package leetcode.two_pointers.lc_1176_diet_plan_performance.java;

// Problem: Diet Plan Performance
// Approach 1/1: Official Editorial #1
// Source: https://leetcode.com/problems/diet-plan-performance/

import java.util.*;

public class Solution1176_DietPlanPerformance {

    public int dietPlanPerformance(
        int[] calories,
        int k,
        int lower,
        int upper
    ) {
        int sum = 0;
        int score = 0;
        for (int i = 0; i < k; i++) {
            sum += calories[i];
        }
        for (int i = k; i < calories.length; i++) {
            if (sum < lower) {
                score--;
            } else if (sum > upper) {
                score++;
            }
            sum += calories[i] - calories[i - k];
        }
        if (sum < lower) {
            score--;
        } else if (sum > upper) {
            score++;
        }
        return score;
    }
}
