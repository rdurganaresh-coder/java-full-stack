package leetcode.dp.lc_1000_minimum_cost_to_merge_stones.java;

// Problem: Minimum Cost to Merge Stones
// Approach 1/3: DP | Memo | Easy & Intuitive Solution
// Source: https://leetcode.com/problems/minimum-cost-to-merge-stones/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1000 - Minimum Cost to Merge Stones (Hard)
 *
 * There are n piles of stones arranged in a row. The i^th pile has stones[i] stones.
 *
 * A move consists of merging exactly k consecutive piles into one pile, and the cost of this move is equal
 * to the total number of stones in these k piles.
 *
 * Return the minimum cost to merge all piles of stones into one pile. If it is impossible, return -1.
 *
 * Example 1:
 *
 * Input: stones = [3,2,4,1], k = 2
 * Output: 20
 * Explanation: We start with [3, 2, 4, 1].
 * We merge [3, 2] for a cost of 5, and we are left with [5, 4, 1].
 * We merge [4, 1] for a cost of 5, and we are left with [5, 5].
 * We merge [5, 5] for a cost of 10, and we are left with [10].
 * The total cost was 20, and this is the minimum possible.
 *
 * Example 2:
 *
 * Input: stones = [3,2,4,1], k = 3
 * Output: -1
 * Explanation: After any merge operation, there are 2 piles left, and we can't merge anymore.  So the task
 * is impossible.
 *
 * Example 3:
 *
 * Input: stones = [3,5,1,2,6], k = 3
 * Output: 25
 * Explanation: We start with [3, 5, 1, 2, 6].
 * We merge [5, 1, 2] for a cost of 8, and we are left with [3, 8, 6].
 * We merge [3, 8, 6] for a cost of 17, and we are left with [17].
 * The total cost was 25, and this is the minimum possible.
 *
 * Constraints:
 *
 * - n == stones.length
 *
 * - 1 <= n <= 30
 *
 * - 1 <= stones[i] <= 100
 *
 * - 2 <= k <= 30
 */
public class Solution1000_MinimumCostToMergeStones_Approach1 {

    int[][] dp;
    int[] prefix;
    int k;

    int INF = Integer.MAX_VALUE / 2;

    public int mergeStones(int[] stones, int k) {

        int n = stones.length;

        // Check if it is possible to end with one pile
        if ((n - 1) % (k - 1) != 0) {
            return -1;
        }

        this.k = k;

        // Prefix sum
        prefix = new int[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + stones[i];
        }

        // Memoization table
        dp = new int[n][n];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return helper(0, n - 1);
    }

    private int helper(int i, int j) {

        // One pile needs no cost
        if (i == j) {
            return 0;
        }

        // Already calculated
        if (dp[i][j] != -1) {
            return dp[i][j];
        }

        int ans = INF;

        // Try every valid split
        for (int mid = i; mid < j; mid += k - 1) {

            int left = helper(i, mid);
            int right = helper(mid + 1, j);

            ans = Math.min(ans, left + right);
        }

        // Can this interval become exactly one pile?
        if ((j - i) % (k - 1) == 0) {

            int sum = prefix[j + 1] - prefix[i];

            ans += sum;
        }

        return dp[i][j] = ans;
    }
}
