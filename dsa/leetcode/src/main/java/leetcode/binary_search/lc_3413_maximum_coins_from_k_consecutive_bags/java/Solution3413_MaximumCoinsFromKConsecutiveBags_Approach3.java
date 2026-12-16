package leetcode.binary_search.lc_3413_maximum_coins_from_k_consecutive_bags.java;

// Problem: Maximum Coins From K Consecutive Bags
// Approach 3/3: Clean readable code using HashMaps 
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
public class Solution3413_MaximumCoinsFromKConsecutiveBags_Approach3 {
    public long maximumCoins(int[][] coins, int k) {
        Arrays.sort(coins, (a, b) -> a[0] - b[0]);
        int n = coins.length;
        long[] prefixSum = new long[n]; // Prefix sum array
        prefixSum[0] = (coins[0][1] - coins[0][0] + 1) * (long) coins[0][2];

        // Build prefix sum array
        for (int i = 1; i < n; i++) {
            prefixSum[i] = prefixSum[i - 1] + (coins[i][1] - coins[i][0] + 1) * (long) coins[i][2];
        }

        TreeMap<Integer, int[]> map = new TreeMap<>(); // Key: left, Value: {right, coins, index}
        for (int i = 0; i < n; i++) {
            map.put(coins[i][0], new int[]{coins[i][1], coins[i][2], i});
        }

        long max = 0;
        // my optimal k window will either end at ith interval or will start from ith interval, the optimal window will never span two intervals paritially
        for (int i = 0; i < n; i++) {
            max = Math.max(max, Math.max(
                value(map, prefixSum, coins[i][1] - k + 1, coins[i][1], false),
                value(map, prefixSum, coins[i][0], coins[i][0] + k - 1, true)
            ));
        }
        return max;
    }

    public long value(TreeMap<Integer, int[]> map, long[] prefixSum, int left, int right, boolean forward) {
        Map.Entry<Integer, int[]> startEntry = map.floorEntry(left) ;
        if (startEntry == null) return 0;

        Map.Entry<Integer, int[]> endEntry =  map.floorEntry(right);
        if (endEntry == null) return 0;

        int startIndex = startEntry.getValue()[2];
        int endIndex = endEntry.getValue()[2];

        long totalCoins = prefixSum[endIndex] - (startIndex > 0 ? prefixSum[startIndex - 1] : 0);

        if (forward) {
            // Adjust for partial interval at the end
            if (endEntry.getValue()[0] > right) {
                long excessLength = endEntry.getValue()[0] - right;
                totalCoins -= excessLength * (long) endEntry.getValue()[1];
            }
        } else {
            // Adjust for partial interval at the start
            if (startEntry.getKey() < left) {
                long excessLength = left - startEntry.getKey();
                totalCoins -= excessLength * (long) startEntry.getValue()[1];
            }
        }

        return totalCoins;
    }
}
