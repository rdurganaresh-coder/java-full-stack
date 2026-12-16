package leetcode.binary_search.lc_3413_maximum_coins_from_k_consecutive_bags.java;

// Problem: Maximum Coins From K Consecutive Bags
// Approach 1/3: [Java/C++/Python] Sliding Window
// Source: https://leetcode.com/problems/maximum-coins-from-k-consecutive-bags/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3413 - Maximum Coins From K Consecutive Bags (Medium)
 *
 * There are an infinite amount of bags on a number line, one bag for each coordinate. Some of these bags
 * contain coins.
 *
 * You are given a 2D array coins, where coins[i] = [l_i, r_i, c_i] denotes that every bag from l_i to r_i
 * contains c_i coins.
 *
 * The segments that coins contain are non-overlapping.
 *
 * You are also given an integer k.
 *
 * Return the maximum amount of coins you can obtain by collecting k consecutive bags.
 *
 * Example 1:
 *
 * Input: coins = [[8,10,1],[1,3,2],[5,6,4]], k = 4
 *
 * Output: 10
 *
 * Explanation:
 *
 * Selecting bags at positions [3, 4, 5, 6] gives the maximum number of coins: 2 + 0 + 4 + 4 = 10.
 *
 * Example 2:
 *
 * Input: coins = [[1,10,3]], k = 2
 *
 * Output: 6
 *
 * Explanation:
 *
 * Selecting bags at positions [1, 2] gives the maximum number of coins: 3 + 3 = 6.
 *
 * Constraints:
 *
 * - 1 <= coins.length <= 10^5
 *
 * - 1 <= k <= 10^9
 *
 * - coins[i] == [l_i, r_i, c_i]
 *
 * - 1 <= l_i <= r_i <= 10^9
 *
 * - 1 <= c_i <= 1000
 *
 * - The given segments are non-overlapping.
 */
public class Solution3413_MaximumCoinsFromKConsecutiveBags_Approach1 {
    public long maximumCoins(int[][] A, int k) {
            Arrays.sort(A, (a, b) -> a[0] - b[0]);
            int n = A.length;
    
            // Start at A[i][0]
            long res = 0, cur = 0;
            for (int i = 0, j = 0; i < n; ++i) {
                while (j < n && A[j][1] <= A[i][0] + k - 1) {
                    cur += 1L * (A[j][1] - A[j][0] + 1) * A[j][2];
                    j++;
                }
                if (j < n) {
                    long part = 1L * Math.max(0, A[i][0] + k - 1 - A[j][0] + 1) * A[j][2];
                    res = Math.max(res, cur + part);
                }
                cur -= 1L * (A[i][1] - A[i][0] + 1) * A[i][2];
            }
    
            // End at A[i][1]
            cur = 0;
            for (int i = 0, j = 0; i < n; ++i) {
                cur += 1L * (A[i][1] - A[i][0] + 1) * A[i][2];
                while (A[j][1] < A[i][1] - k + 1) {
                    cur -= 1L * (A[j][1] - A[j][0] + 1) * A[j][2];
                    j++;
                }
                long part = 1L * Math.max(0, A[i][1] - k - A[j][0] + 1) * A[j][2];
                res = Math.max(res, cur - part);
            }
    
            return res;
        }
}
