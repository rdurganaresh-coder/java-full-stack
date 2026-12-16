package leetcode.dp.lc_0887_super_egg_drop.java;

// Problem: Super Egg Drop
// Approach 1/2: [Hard -> Easy🔥] | DP with Binary Search Optimization Explanation🚀 | Java, C++, Python, JavaScript
// Source: https://leetcode.com/problems/super-egg-drop/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #887 - Super Egg Drop (Hard)
 *
 * You are given k identical eggs and you have access to a building with n floors labeled from 1 to n.
 *
 * You know that there exists a floor f where 0 <= f <= n such that any egg dropped at a floor higher than f
 * will break, and any egg dropped at or below floor f will not break.
 *
 * Each move, you may take an unbroken egg and drop it from any floor x (where 1 <= x <= n). If the egg
 * breaks, you can no longer use it. However, if the egg does not break, you may reuse it in future moves.
 *
 * Return the minimum number of moves that you need to determine with certainty what the value of f is.
 *
 * Example 1:
 *
 * Input: k = 1, n = 2
 * Output: 2
 * Explanation:
 * Drop the egg from floor 1. If it breaks, we know that f = 0.
 * Otherwise, drop the egg from floor 2. If it breaks, we know that f = 1.
 * If it does not break, then we know f = 2.
 * Hence, we need at minimum 2 moves to determine with certainty what the value of f is.
 *
 * Example 2:
 *
 * Input: k = 2, n = 6
 * Output: 3
 *
 * Example 3:
 *
 * Input: k = 3, n = 14
 * Output: 4
 *
 * Constraints:
 *
 * - 1 <= k <= 100
 *
 * - 1 <= n <= 10^4
 */
public class Solution0887_SuperEggDrop_Approach1 {
    int[][] dp;

    public int superEggDrop(int k, int n) {
        dp = new int[k + 1][n + 1];
        for (int[] row : dp)
            Arrays.fill(row, -1);
        return solve(k, n);
    }

    int solve(int eggs, int floors) {
        if (floors <= 1 || eggs == 1)
            return floors;

        if (dp[eggs][floors] != -1)
            return dp[eggs][floors];

        int low = 1, high = floors;
        int ans = Integer.MAX_VALUE;

        // Binary search to find the optimal floor to drop the egg
        while (low <= high) {
            int mid = (low + high) / 2;

            int breakCase = solve(eggs - 1, mid - 1);
            int notBreakCase = solve(eggs, floors - mid);

            // Attempts in worst case for current mid
            int temp = 1 + Math.max(breakCase, notBreakCase);
            ans = Math.min(ans, temp);

            if (breakCase > notBreakCase)
                high = mid - 1; // Attempt was too high, focus on lower floors
            else
                low = mid + 1;  // Attempt was too low, focus on higher floors
        }

        return dp[eggs][floors] = ans;
    }
}
