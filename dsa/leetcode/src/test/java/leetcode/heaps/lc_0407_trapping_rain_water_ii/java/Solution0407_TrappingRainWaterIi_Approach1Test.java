package leetcode.heaps.lc_0407_trapping_rain_water_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0407_TrappingRainWaterIi_Approach1}.
 * Problem: Trapping Rain Water II - https://leetcode.com/problems/trapping-rain-water-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0407_TrappingRainWaterIi_Approach1Test {

    private final Solution0407_TrappingRainWaterIi_Approach1 solution = new Solution0407_TrappingRainWaterIi_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  heightMap = [[1,4,3,1,3,2],[3,2,1,3,2,4],[2,3,3,2,3,1]]
        // Output: 4
        int[][] heightMap = new int[][]{{1, 4, 3, 1, 3, 2}, {3, 2, 1, 3, 2, 4}, {2, 3, 3, 2, 3, 1}};
        int expected = 4;

        int actual = solution.trapRainWater(heightMap);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  heightMap = [[3,3,3,3,3],[3,2,2,2,3],[3,2,1,2,3],[3,2,2,2,3],[3,3,3,3,3]]
        // Output: 10
        int[][] heightMap = new int[][]{{3, 3, 3, 3, 3}, {3, 2, 2, 2, 3}, {3, 2, 1, 2, 3}, {3, 2, 2, 2, 3}, {3, 3, 3, 3, 3}};
        int expected = 10;

        int actual = solution.trapRainWater(heightMap);

        assertEquals(expected, actual);
    }
}
