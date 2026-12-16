package leetcode.dp.lc_0123_best_time_to_buy_and_sell_stock_iii.java;

// Problem: Best Time to Buy and Sell Stock III
// Approach 2/2: 🏆 100% Beat | Two O(n) Solutions: Prefix-Suffix & State Machine DP | O(1) Space
// Source: https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #123 - Best Time to Buy and Sell Stock III (Hard)
 *
 * You are given an array prices where prices[i] is the price of a given stock on the i^th day.
 *
 * Find the maximum profit you can achieve. You may complete at most two transactions.
 *
 * Note: You may not engage in multiple transactions simultaneously (i.e., you must sell the stock before
 * you buy again).
 *
 * Example 1:
 *
 * Input: prices = [3,3,5,0,0,3,1,4]
 * Output: 6
 * Explanation: Buy on day 4 (price = 0) and sell on day 6 (price = 3), profit = 3-0 = 3.
 * Then buy on day 7 (price = 1) and sell on day 8 (price = 4), profit = 4-1 = 3.
 *
 * Example 2:
 *
 * Input: prices = [1,2,3,4,5]
 * Output: 4
 * Explanation: Buy on day 1 (price = 1) and sell on day 5 (price = 5), profit = 5-1 = 4.
 * Note that you cannot buy on day 1, buy on day 2 and sell them later, as you are engaging multiple
 * transactions at the same time. You must sell before buying again.
 *
 * Example 3:
 *
 * Input: prices = [7,6,4,3,1]
 * Output: 0
 * Explanation: In this case, no transaction is done, i.e. max profit = 0.
 *
 * Constraints:
 *
 * - 1 <= prices.length <= 10^5
 *
 * - 0 <= prices[i] <= 10^5
 */
public class Solution0123_BestTimeToBuyAndSellStockIii_Approach2 {
    public int maxProfit(int[] prices) {
        int n = prices.length;

        int[] suffixProfit = new int[n];

        int maxPrice = prices[n - 1];

        for (int i = n - 1; i >= 0; i--) {
            maxPrice = Math.max(maxPrice, prices[i]);
            suffixProfit[i] = maxPrice - prices[i];
        }

        int minPrice = prices[0];
        int prefixProfit = 0;
        int answer = suffixProfit[0];

        for (int i = 1; i < n; i++) {
            prefixProfit = Math.max(prefixProfit, prices[i] - minPrice);
            minPrice = Math.min(minPrice, prices[i]);
            answer = Math.max(answer, prefixProfit + suffixProfit[i]);
        }

        return answer;
    }
}
