package leetcode.dp.lc_0121_best_time_to_buy_and_sell_stock.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0121_BestTimeToBuyAndSellStock_Approach1}.
 * Problem: Best Time to Buy and Sell Stock - https://leetcode.com/problems/best-time-to-buy-and-sell-stock/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0121_BestTimeToBuyAndSellStock_Approach1Test {

    private final Solution0121_BestTimeToBuyAndSellStock_Approach1 solution = new Solution0121_BestTimeToBuyAndSellStock_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  prices = [7,1,5,3,6,4]
        // Output: 5
        int[] prices = new int[]{7, 1, 5, 3, 6, 4};
        int expected = 5;

        int actual = solution.maxProfit(prices);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  prices = [7,6,4,3,1]
        // Output: 0
        int[] prices = new int[]{7, 6, 4, 3, 1};
        int expected = 0;

        int actual = solution.maxProfit(prices);

        assertEquals(expected, actual);
    }
}
