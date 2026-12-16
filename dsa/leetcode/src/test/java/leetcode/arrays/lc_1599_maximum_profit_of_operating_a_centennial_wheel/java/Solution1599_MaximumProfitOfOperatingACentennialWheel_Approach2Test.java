package leetcode.arrays.lc_1599_maximum_profit_of_operating_a_centennial_wheel.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1599_MaximumProfitOfOperatingACentennialWheel_Approach2}.
 * Problem: Maximum Profit of Operating a Centennial Wheel - https://leetcode.com/problems/maximum-profit-of-operating-a-centennial-wheel/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1599_MaximumProfitOfOperatingACentennialWheel_Approach2Test {

    private final Solution1599_MaximumProfitOfOperatingACentennialWheel_Approach2 solution = new Solution1599_MaximumProfitOfOperatingACentennialWheel_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  customers = [8,3], boardingCost = 5, runningCost = 6
        // Output: 3
        int[] customers = new int[]{8, 3};
        int boardingCost = 5;
        int runningCost = 6;
        int expected = 3;

        int actual = solution.minOperationsMaxProfit(customers, boardingCost, runningCost);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  customers = [10,9,6], boardingCost = 6, runningCost = 4
        // Output: 7
        int[] customers = new int[]{10, 9, 6};
        int boardingCost = 6;
        int runningCost = 4;
        int expected = 7;

        int actual = solution.minOperationsMaxProfit(customers, boardingCost, runningCost);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  customers = [3,4,0,5,1], boardingCost = 1, runningCost = 92
        // Output: -1
        int[] customers = new int[]{3, 4, 0, 5, 1};
        int boardingCost = 1;
        int runningCost = 92;
        int expected = -1;

        int actual = solution.minOperationsMaxProfit(customers, boardingCost, runningCost);

        assertEquals(expected, actual);
    }
}
