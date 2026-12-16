package leetcode.dp.lc_0188_best_time_to_buy_and_sell_stock_iv.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0188_BestTimeToBuyAndSellStockIv}.
 * Problem: Best Time to Buy and Sell Stock IV - https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iv/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0188_BestTimeToBuyAndSellStockIvTest {

    private final Solution0188_BestTimeToBuyAndSellStockIv solution = new Solution0188_BestTimeToBuyAndSellStockIv();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  k = 2, prices = [2,4,1]
        // Output: 2
        int k = 2;
        int[] prices = new int[]{2, 4, 1};
        int expected = 2;

        int actual = solution.maxProfit(k, prices);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  k = 2, prices = [3,2,6,5,0,3]
        // Output: 7
        int k = 2;
        int[] prices = new int[]{3, 2, 6, 5, 0, 3};
        int expected = 7;

        int actual = solution.maxProfit(k, prices);

        assertEquals(expected, actual);
    }
}
