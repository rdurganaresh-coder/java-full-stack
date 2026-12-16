package leetcode.arrays.lc_1133_largest_unique_number.java;

// Problem: Largest Unique Number
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/largest-unique-number/

import java.util.*;

public class Solution1133_LargestUniqueNumber_Approach3 {

    public int largestUniqueNumber(int[] nums) {
        // Create a HashMap to store the frequency of each number
        Map<Integer, Integer> frequencyMap = new HashMap<>();

        // Populate the frequencyMap
        for (int num : nums) {
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
        }

        // Initialize the result to -1 (default if no unique number is found)
        int largestUnique = -1;

        for (int num : frequencyMap.keySet()) {
            // Check if the number appears only once and is larger than the current largestUnique
            if (frequencyMap.get(num) == 1 && num > largestUnique) {
                largestUnique = num;
            }
        }

        return largestUnique;
    }
}
