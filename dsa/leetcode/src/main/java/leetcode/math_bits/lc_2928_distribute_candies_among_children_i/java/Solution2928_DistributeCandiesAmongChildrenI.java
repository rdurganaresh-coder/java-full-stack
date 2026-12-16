package leetcode.math_bits.lc_2928_distribute_candies_among_children_i.java;

// Problem: Distribute Candies Among Children I
// Approach 1/1: [Maths Solution 🔥] | Beginner Friendly Explanation🚀 | Java, Python, C++, JavaScript
// Source: https://leetcode.com/problems/distribute-candies-among-children-i/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2928 - Distribute Candies Among Children I (Easy)
 *
 * You are given two positive integers n and limit.
 *
 * Return the total number of ways to distribute n candies among 3 children such that no child gets more
 * than limit candies.
 *
 * Example 1:
 *
 * Input: n = 5, limit = 2
 * Output: 3
 * Explanation: There are 3 ways to distribute 5 candies such that no child gets more than 2 candies: (1, 2,
 * 2), (2, 1, 2) and (2, 2, 1).
 *
 * Example 2:
 *
 * Input: n = 3, limit = 3
 * Output: 10
 * Explanation: There are 10 ways to distribute 3 candies such that no child gets more than 3 candies: (0,
 * 0, 3), (0, 1, 2), (0, 2, 1), (0, 3, 0), (1, 0, 2), (1, 1, 1), (1, 2, 0), (2, 0, 1), (2, 1, 0) and (3, 0,
 * 0).
 *
 * Constraints:
 *
 * - 1 <= n <= 50
 *
 * - 1 <= limit <= 50
 */
public class Solution2928_DistributeCandiesAmongChildrenI {
    public int distributeCandies(int n, int limit) {
        int min = Math.max(0, n - 2 * limit); // Minimum candies first child can take
        int max = Math.min(n, limit);         // Maximum candies first child can take
        int ways = 0;

        for (int i = min; i <= max; i++) {
            int N = n - i; // Remaining candies after giving i to first child

            int minCh2 = Math.max(0, N - limit);  // Minimum for second child
            int maxCh2 = Math.min(N, limit);      // Maximum for second child

            ways += maxCh2 - minCh2 + 1; // Valid combinations for second and third child
        }

        return ways;
    }
}
