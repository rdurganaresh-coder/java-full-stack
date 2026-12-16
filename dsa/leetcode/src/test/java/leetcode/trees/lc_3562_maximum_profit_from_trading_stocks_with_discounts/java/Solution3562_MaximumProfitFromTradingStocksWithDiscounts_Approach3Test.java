package leetcode.trees.lc_3562_maximum_profit_from_trading_stocks_with_discounts.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3562_MaximumProfitFromTradingStocksWithDiscounts_Approach3}.
 * Problem: Maximum Profit from Trading Stocks with Discounts - https://leetcode.com/problems/maximum-profit-from-trading-stocks-with-discounts/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3562_MaximumProfitFromTradingStocksWithDiscounts_Approach3Test {

    private final Solution3562_MaximumProfitFromTradingStocksWithDiscounts_Approach3 solution = new Solution3562_MaximumProfitFromTradingStocksWithDiscounts_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 2, present = [1,2], future = [4,3], hierarchy = [[1,2]], budget = 3
        // Output: 5
        int n = 2;
        int[] present = new int[]{1, 2};
        int[] future = new int[]{4, 3};
        int[][] hierarchy = new int[][]{{1, 2}};
        int budget = 3;
        int expected = 5;

        int actual = solution.maxProfit(n, present, future, hierarchy, budget);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 2, present = [3,4], future = [5,8], hierarchy = [[1,2]], budget = 4
        // Output: 4
        int n = 2;
        int[] present = new int[]{3, 4};
        int[] future = new int[]{5, 8};
        int[][] hierarchy = new int[][]{{1, 2}};
        int budget = 4;
        int expected = 4;

        int actual = solution.maxProfit(n, present, future, hierarchy, budget);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 3, present = [4,6,8], future = [7,9,11], hierarchy = [[1,2],[1,3]], budget = 10
        // Output: 10
        int n = 3;
        int[] present = new int[]{4, 6, 8};
        int[] future = new int[]{7, 9, 11};
        int[][] hierarchy = new int[][]{{1, 2}, {1, 3}};
        int budget = 10;
        int expected = 10;

        int actual = solution.maxProfit(n, present, future, hierarchy, budget);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 4")
    void example4() {
        // Input:  n = 3, present = [5,2,3], future = [8,5,6], hierarchy = [[1,2],[2,3]], budget = 7
        // Output: 12
        int n = 3;
        int[] present = new int[]{5, 2, 3};
        int[] future = new int[]{8, 5, 6};
        int[][] hierarchy = new int[][]{{1, 2}, {2, 3}};
        int budget = 7;
        int expected = 12;

        int actual = solution.maxProfit(n, present, future, hierarchy, budget);

        assertEquals(expected, actual);
    }
}
