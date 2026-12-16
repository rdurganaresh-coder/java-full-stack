package leetcode.arrays.lc_1711_count_good_meals.java;

// Problem: Count Good Meals
// Approach 3/3: Checking All Powers of 2 is Unnecessary | Easy O(n) Mathematical HashMap Java Solution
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
public class Solution1711_CountGoodMeals_Approach3 {
    int MOD = (int) 1e9 + 7;

    public int countPairs(int[] deliciousness) {
        long ans = 0;
        Map<Integer, Integer> map = new HashMap<>();

        for (int d : deliciousness)
            map.merge(d, 1, Integer::sum);

        int zero = map.getOrDefault(0, 0);

        for (Integer key : map.keySet()) {
            if (key == 0)
                continue;

            int freq = map.get(key);
            int ceil = ceilPowerOf2(key);

            if (key == ceil) {
                ans = (ans + (long) freq * (freq - 1) / 2) % MOD;
                ans = (ans + (long) freq * zero) % MOD;
            } else
                ans = (ans + (long) freq * map.getOrDefault(ceil - key, 0)) % MOD;
        }

        return (int) ans;
    }

    public int ceilPowerOf2(int n) {
        if (n <= 1)
            return 1;

        if ((n & (n - 1)) == 0)
            return n;

        return 1 << (32 - Integer.numberOfLeadingZeros(n));
    }
}
