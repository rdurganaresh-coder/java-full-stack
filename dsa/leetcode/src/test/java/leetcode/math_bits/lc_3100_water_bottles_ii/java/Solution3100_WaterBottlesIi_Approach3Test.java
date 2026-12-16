package leetcode.math_bits.lc_3100_water_bottles_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3100_WaterBottlesIi_Approach3}.
 * Problem: Water Bottles II - https://leetcode.com/problems/water-bottles-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3100_WaterBottlesIi_Approach3Test {

    private final Solution3100_WaterBottlesIi_Approach3 solution = new Solution3100_WaterBottlesIi_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  numBottles = 13, numExchange = 6
        // Output: 15
        int numBottles = 13;
        int x = 6;
        int expected = 15;

        int actual = solution.maxBottlesDrunk(numBottles, x);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  numBottles = 10, numExchange = 3
        // Output: 13
        int numBottles = 10;
        int x = 3;
        int expected = 13;

        int actual = solution.maxBottlesDrunk(numBottles, x);

        assertEquals(expected, actual);
    }
}
