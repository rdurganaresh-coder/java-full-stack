package leetcode.math_bits.lc_1518_water_bottles.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1518_WaterBottles_Approach1}.
 * Problem: Water Bottles - https://leetcode.com/problems/water-bottles/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1518_WaterBottles_Approach1Test {

    private final Solution1518_WaterBottles_Approach1 solution = new Solution1518_WaterBottles_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  numBottles = 9, numExchange = 3
        // Output: 13
        int numBottles = 9;
        int numExchange = 3;
        int expected = 13;

        int actual = solution.numWaterBottles(numBottles, numExchange);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  numBottles = 15, numExchange = 4
        // Output: 19
        int numBottles = 15;
        int numExchange = 4;
        int expected = 19;

        int actual = solution.numWaterBottles(numBottles, numExchange);

        assertEquals(expected, actual);
    }
}
