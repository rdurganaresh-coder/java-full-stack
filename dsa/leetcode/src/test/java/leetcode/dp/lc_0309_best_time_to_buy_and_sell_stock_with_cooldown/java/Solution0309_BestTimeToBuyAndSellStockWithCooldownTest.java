package leetcode.dp.lc_0309_best_time_to_buy_and_sell_stock_with_cooldown.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0309_BestTimeToBuyAndSellStockWithCooldown}.
 * Problem: Best Time to Buy and Sell Stock with Cooldown - https://leetcode.com/problems/best-time-to-buy-and-sell-stock-with-cooldown/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0309_BestTimeToBuyAndSellStockWithCooldownTest {

    private final Solution0309_BestTimeToBuyAndSellStockWithCooldown solution = new Solution0309_BestTimeToBuyAndSellStockWithCooldown();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  prices = [1,2,3,0,2]
        // Output: 3
        int[] prices = new int[]{1, 2, 3, 0, 2};
        int expected = 3;

        int actual = solution.maxProfit(prices);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  prices = [1]
        // Output: 0
        int[] prices = new int[]{1};
        int expected = 0;

        int actual = solution.maxProfit(prices);

        assertEquals(expected, actual);
    }
}
