package leetcode.dp.lc_2110_number_of_smooth_descent_periods_of_a_stock.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2110_NumberOfSmoothDescentPeriodsOfAStock_Approach2}.
 * Problem: Number of Smooth Descent Periods of a Stock - https://leetcode.com/problems/number-of-smooth-descent-periods-of-a-stock/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2110_NumberOfSmoothDescentPeriodsOfAStock_Approach2Test {

    private final Solution2110_NumberOfSmoothDescentPeriodsOfAStock_Approach2 solution = new Solution2110_NumberOfSmoothDescentPeriodsOfAStock_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  prices = [3,2,1,4]
        // Output: 7
        int[] prices = new int[]{3, 2, 1, 4};
        long expected = 7L;

        long actual = solution.getDescentPeriods(prices);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  prices = [8,6,7,7]
        // Output: 4
        int[] prices = new int[]{8, 6, 7, 7};
        long expected = 4L;

        long actual = solution.getDescentPeriods(prices);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  prices = [1]
        // Output: 1
        int[] prices = new int[]{1};
        long expected = 1L;

        long actual = solution.getDescentPeriods(prices);

        assertEquals(expected, actual);
    }
}
