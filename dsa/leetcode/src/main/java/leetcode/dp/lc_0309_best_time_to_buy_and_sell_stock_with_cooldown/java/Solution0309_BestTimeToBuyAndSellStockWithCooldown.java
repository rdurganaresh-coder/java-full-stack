package leetcode.dp.lc_0309_best_time_to_buy_and_sell_stock_with_cooldown.java;

// Problem: Best Time to Buy and Sell Stock with Cooldown
// Approach 1/1: NeetCode Optimal Java
// Source: https://leetcode.com/problems/best-time-to-buy-and-sell-stock-with-cooldown/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #309 - Best Time to Buy and Sell Stock with Cooldown (Medium)
 *
 * You are given an array prices where prices[i] is the price of a given stock on the i^th day.
 *
 * Find the maximum profit you can achieve. You may complete as many transactions as you like (i.e., buy one
 * and sell one share of the stock multiple times) with the following restrictions:
 *
 * - After you sell your stock, you cannot buy stock on the next day (i.e., cooldown one day).
 *
 * Note: You may not engage in multiple transactions simultaneously (i.e., you must sell the stock before
 * you buy again).
 *
 * Example 1:
 *
 * Input: prices = [1,2,3,0,2]
 * Output: 3
 * Explanation: transactions = [buy, sell, cooldown, buy, sell]
 *
 * Example 2:
 *
 * Input: prices = [1]
 * Output: 0
 *
 * Constraints:
 *
 * - 1 <= prices.length <= 5000
 *
 * - 0 <= prices[i] <= 1000
 */
public class Solution0309_BestTimeToBuyAndSellStockWithCooldown {

    public int maxProfit(int[] prices) {
        Map<String, Integer> cache = new HashMap<>();
        return dfs(prices, cache, 0, true);
    }

    public int dfs(
        int[] prices,
        Map<String, Integer> cache,
        int index,
        boolean buying
    ) {
        if (index >= prices.length) {
            return 0;
        }
        String key = index + "-" + buying;

        if (cache.containsKey(key)) {
            return cache.get(key);
        }

        int cooldown = dfs(prices, cache, index + 1, buying);
        int buyOsell = Integer.MIN_VALUE;

        if (buying) {
            buyOsell = dfs(prices, cache, index + 1, !buying) - prices[index];
        } else {
            buyOsell = dfs(prices, cache, index + 2, !buying) + prices[index];
        }

        cache.put(key, Math.max(buyOsell, cooldown));
        return cache.get(key);
    }
}
