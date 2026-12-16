package leetcode.dp.lc_0714_best_time_to_buy_and_sell_stock_with_transaction_fee.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0714_BestTimeToBuyAndSellStockWithTransactionFee}.
 * Problem: Best Time to Buy and Sell Stock with Transaction Fee - https://leetcode.com/problems/best-time-to-buy-and-sell-stock-with-transaction-fee/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0714_BestTimeToBuyAndSellStockWithTransactionFeeTest {

    private final Solution0714_BestTimeToBuyAndSellStockWithTransactionFee solution = new Solution0714_BestTimeToBuyAndSellStockWithTransactionFee();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  prices = [1,3,2,8,4,9], fee = 2
        // Output: 8
        int[] prices = new int[]{1, 3, 2, 8, 4, 9};
        int fee = 2;
        int expected = 8;

        int actual = solution.maxProfit(prices, fee);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  prices = [1,3,7,5,10,3], fee = 3
        // Output: 6
        int[] prices = new int[]{1, 3, 7, 5, 10, 3};
        int fee = 3;
        int expected = 6;

        int actual = solution.maxProfit(prices, fee);

        assertEquals(expected, actual);
    }
}
