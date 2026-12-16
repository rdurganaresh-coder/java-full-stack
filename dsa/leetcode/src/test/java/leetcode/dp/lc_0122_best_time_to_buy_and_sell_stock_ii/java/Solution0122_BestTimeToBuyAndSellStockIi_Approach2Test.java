package leetcode.dp.lc_0122_best_time_to_buy_and_sell_stock_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0122_BestTimeToBuyAndSellStockIi_Approach2}.
 * Problem: Best Time to Buy and Sell Stock II - https://leetcode.com/problems/best-time-to-buy-and-sell-stock-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0122_BestTimeToBuyAndSellStockIi_Approach2Test {

    private final Solution0122_BestTimeToBuyAndSellStockIi_Approach2 solution = new Solution0122_BestTimeToBuyAndSellStockIi_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  prices = [7,1,5,3,6,4]
        // Output: 7
        int[] prices = new int[]{7, 1, 5, 3, 6, 4};
        int expected = 7;

        int actual = solution.maxProfit(prices);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  prices = [1,2,3,4,5]
        // Output: 4
        int[] prices = new int[]{1, 2, 3, 4, 5};
        int expected = 4;

        int actual = solution.maxProfit(prices);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  prices = [7,6,4,3,1]
        // Output: 0
        int[] prices = new int[]{7, 6, 4, 3, 1};
        int expected = 0;

        int actual = solution.maxProfit(prices);

        assertEquals(expected, actual);
    }
}
