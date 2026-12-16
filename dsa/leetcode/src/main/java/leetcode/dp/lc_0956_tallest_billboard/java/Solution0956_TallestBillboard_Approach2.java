package leetcode.dp.lc_0956_tallest_billboard.java;

// Problem: Tallest Billboard
// Approach 2/2: Official Editorial #2
// Source: https://leetcode.com/problems/tallest-billboard/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #956 - Tallest Billboard (Hard)
 *
 * You are installing a billboard and want it to have the largest height. The billboard will have two steel
 * supports, one on each side. Each steel support must be an equal height.
 *
 * You are given a collection of rods that can be welded together. For example, if you have rods of lengths
 * 1, 2, and 3, you can weld them together to make a support of length 6.
 *
 * Return the largest possible height of your billboard installation. If you cannot support the billboard,
 * return 0.
 *
 * Example 1:
 *
 * Input: rods = [1,2,3,6]
 * Output: 6
 * Explanation: We have two disjoint subsets {1,2,3} and {6}, which have the same sum = 6.
 *
 * Example 2:
 *
 * Input: rods = [1,2,3,4,5,6]
 * Output: 10
 * Explanation: We have two disjoint subsets {2,3,5} and {4,6}, which have the same sum = 10.
 *
 * Example 3:
 *
 * Input: rods = [1,2]
 * Output: 0
 * Explanation: The billboard cannot be supported, so we return 0.
 *
 * Constraints:
 *
 * - 1 <= rods.length <= 20
 *
 * - 1 <= rods[i] <= 1000
 *
 * - sum(rods[i]) <= 5000
 */
public class Solution0956_TallestBillboard_Approach2 {

    public int tallestBillboard(int[] rods) {
        // dp[taller - shorter] = taller
        Map<Integer, Integer> dp = new HashMap<>();
        dp.put(0, 0);

        for (int r : rods) {
            // newDp means we don't add r to these stands.
            Map<Integer, Integer> newDp = new HashMap<>(dp);

            for (Map.Entry<Integer, Integer> entry : dp.entrySet()) {
                int diff = entry.getKey();
                int taller = entry.getValue();
                int shorter = taller - diff;

                // Add r to the taller stand, thus the height difference is increased to diff + r.
                int newTaller = newDp.getOrDefault(diff + r, 0);
                newDp.put(diff + r, Math.max(newTaller, taller + r));

                // Add r to the shorter stand, the height difference is expressed as abs(shorter + r - taller).
                int newDiff = Math.abs(shorter + r - taller);
                int newTaller2 = Math.max(shorter + r, taller);
                newDp.put(
                    newDiff,
                    Math.max(newTaller2, newDp.getOrDefault(newDiff, 0))
                );
            }

            dp = newDp;
        }

        // Return the maximum height with 0 difference.
        return dp.getOrDefault(0, 0);
    }
}
