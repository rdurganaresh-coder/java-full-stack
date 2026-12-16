package leetcode.dp.lc_0042_trapping_rain_water.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0042_TrappingRainWater_Approach3}.
 * Problem: Trapping Rain Water - https://leetcode.com/problems/trapping-rain-water/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0042_TrappingRainWater_Approach3Test {

    private final Solution0042_TrappingRainWater_Approach3 solution = new Solution0042_TrappingRainWater_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  height = [0,1,0,2,1,0,1,3,2,1,2,1]
        // Output: 6
        int[] heights = new int[]{0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
        int expected = 6;

        int actual = solution.trap(heights);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  height = [4,2,0,3,2,5]
        // Output: 9
        int[] heights = new int[]{4, 2, 0, 3, 2, 5};
        int expected = 9;

        int actual = solution.trap(heights);

        assertEquals(expected, actual);
    }
}
