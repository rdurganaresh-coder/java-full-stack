package leetcode.dp.lc_0188_best_time_to_buy_and_sell_stock_iv.java;

// Problem: Best Time to Buy and Sell Stock IV
// Approach 1/1: Top-Down DP
// Source: https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iv/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #188 - Best Time to Buy and Sell Stock IV (Hard)
 *
 * You are given an integer array prices where prices[i] is the price of a given stock on the i^th day, and
 * an integer k.
 *
 * Find the maximum profit you can achieve. You may complete at most k transactions: i.e. you may buy at
 * most k times and sell at most k times.
 *
 * Note: You may not engage in multiple transactions simultaneously (i.e., you must sell the stock before
 * you buy again).
 *
 * Example 1:
 *
 * Input: k = 2, prices = [2,4,1]
 * Output: 2
 * Explanation: Buy on day 1 (price = 2) and sell on day 2 (price = 4), profit = 4-2 = 2.
 *
 * Example 2:
 *
 * Input: k = 2, prices = [3,2,6,5,0,3]
 * Output: 7
 * Explanation: Buy on day 2 (price = 2) and sell on day 3 (price = 6), profit = 6-2 = 4. Then buy on day 5
 * (price = 0) and sell on day 6 (price = 3), profit = 3-0 = 3.
 *
 * Constraints:
 *
 * - 1 <= k <= 100
 *
 * - 1 <= prices.length <= 1000
 *
 * - 0 <= prices[i] <= 1000
 */
public class Solution0188_BestTimeToBuyAndSellStockIv {
    int[][][] dp;

    public int f(int[] v, int i, int k, boolean on) {
        if (i >= v.length) return 0;
        if (dp[i][k][on ? 1 : 0] != -1) return dp[i][k][on ? 1 : 0];

        int profit = 0;
        profit = Math.max(profit, f(v, i + 1, k, on));
        if (on) {
            profit = Math.max(profit, v[i] + f(v, i + 1, k - 1, false));
        } else if (k > 0) {
            profit = Math.max(profit, f(v, i + 1, k, true) - v[i]);
        }
        return dp[i][k][on ? 1 : 0] = profit;
    }

    public int maxProfit(int k, int[] prices) {
        dp = new int[prices.length][k + 1][2];
        for (int[][] arr2d : dp) {
            for (int[] arr1d : arr2d) {
                Arrays.fill(arr1d, -1);
            }
        }
        return f(prices, 0, k, false);
    }
}
