package leetcode.arrays.lc_1711_count_good_meals.java;

// Problem: Count Good Meals
// Approach 2/3: count-good-meals
// Source: https://leetcode.com/problems/count-good-meals/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1711 - Count Good Meals (Medium)
 *
 * A good meal is a meal that contains exactly two different food items with a sum of deliciousness equal to
 * a power of two.
 *
 * You can pick any two different foods to make a good meal.
 *
 * Given an array of integers deliciousness where deliciousness[i] is the deliciousness of the i^th item of
 * food, return the number of different good meals you can make from this list modulo 10^9 + 7.
 *
 * Note that items with different indices are considered different even if they have the same deliciousness
 * value.
 *
 * Example 1:
 *
 * Input: deliciousness = [1,3,5,7,9]
 * Output: 4
 * Explanation: The good meals are (1,3), (1,7), (3,5) and, (7,9).
 * Their respective sums are 4, 8, 8, and 16, all of which are powers of 2.
 *
 * Example 2:
 *
 * Input: deliciousness = [1,1,1,3,3,3,7]
 * Output: 15
 * Explanation: The good meals are (1,1) with 3 ways, (1,3) with 9 ways, and (1,7) with 3 ways.
 *
 * Constraints:
 *
 * - 1 <= deliciousness.length <= 10^5
 *
 * - 0 <= deliciousness[i] <= 2^20
 */
public class Solution1711_CountGoodMeals_Approach2 {
    public int countPairs(int[] deliciousness) {
        // Define the modulo as per the problem statement
        final int MOD = 1_000_000_007;
        
        // Use a HashMap to store the frequency of each deliciousness value
        Map<Integer, Integer> map = new HashMap<>();
        int count = 0;
        
        // Iterate over the array
        for (int num : deliciousness) {
            // Check for all powers of 2 up to the maximum possible sum (2^21 > 2 * 10^5)
            for (int power = 1; power <= (1 << 21); power <<= 1) {
                // Calculate the complement value needed to form a power of 2
                int complement = power - num;
                // Add the frequency of the complement to the count if it exists in the map
                count = (count + map.getOrDefault(complement, 0)) % MOD;
            }
            // Update the frequency of the current deliciousness value in the map
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        
        return count;
    }

    public static void main(String[] args) {
        Solution solution = new Solution1711_CountGoodMeals_Approach2();

        // Test case 1
        int[] deliciousness1 = {1, 3, 5, 7, 9};
        System.out.println(solution.countPairs(deliciousness1)); // Output: 4

        // Test case 2
        int[] deliciousness2 = {1, 1, 1, 3, 3, 3, 7};
        System.out.println(solution.countPairs(deliciousness2)); // Output: 15
    }
}
