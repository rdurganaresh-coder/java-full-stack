package leetcode.dp.lc_1691_maximum_height_by_stacking_cuboids.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1691_MaximumHeightByStackingCuboids_Approach2}.
 * Problem: Maximum Height by Stacking Cuboids - https://leetcode.com/problems/maximum-height-by-stacking-cuboids/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1691_MaximumHeightByStackingCuboids_Approach2Test {

    private final Solution1691_MaximumHeightByStackingCuboids_Approach2 solution = new Solution1691_MaximumHeightByStackingCuboids_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  cuboids = [[50,45,20],[95,37,53],[45,23,12]]
        // Output: 190
        int[][] cuboids = new int[][]{{50, 45, 20}, {95, 37, 53}, {45, 23, 12}};
        int expected = 190;

        int actual = solution.maxHeight(cuboids);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  cuboids = [[38,25,45],[76,35,3]]
        // Output: 76
        int[][] cuboids = new int[][]{{38, 25, 45}, {76, 35, 3}};
        int expected = 76;

        int actual = solution.maxHeight(cuboids);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  cuboids = [[7,11,17],[7,17,11],[11,7,17],[11,17,7],[17,7,11],[17,11,7]]
        // Output: 102
        int[][] cuboids = new int[][]{{7, 11, 17}, {7, 17, 11}, {11, 7, 17}, {11, 17, 7}, {17, 7, 11}, {17, 11, 7}};
        int expected = 102;

        int actual = solution.maxHeight(cuboids);

        assertEquals(expected, actual);
    }
}
