package leetcode.dp.lc_3573_best_time_to_buy_and_sell_stock_v.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3573_BestTimeToBuyAndSellStockV_Approach2}.
 * Problem: Best Time to Buy and Sell Stock V - https://leetcode.com/problems/best-time-to-buy-and-sell-stock-v/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3573_BestTimeToBuyAndSellStockV_Approach2Test {

    private final Solution3573_BestTimeToBuyAndSellStockV_Approach2 solution = new Solution3573_BestTimeToBuyAndSellStockV_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  prices = [1,7,9,8,2], k = 2
        // Output: 14
        int[] prices = new int[]{1, 7, 9, 8, 2};
        int k = 2;
        long expected = 14L;

        long actual = solution.maximumProfit(prices, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  prices = [12,16,19,19,8,1,19,13,9], k = 3
        // Output: 36
        int[] prices = new int[]{12, 16, 19, 19, 8, 1, 19, 13, 9};
        int k = 3;
        long expected = 36L;

        long actual = solution.maximumProfit(prices, k);

        assertEquals(expected, actual);
    }
}
