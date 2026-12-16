package leetcode.dp.lc_2088_count_fertile_pyramids_in_a_land.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2088_CountFertilePyramidsInALand_Approach3}.
 * Problem: Count Fertile Pyramids in a Land - https://leetcode.com/problems/count-fertile-pyramids-in-a-land/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2088_CountFertilePyramidsInALand_Approach3Test {

    private final Solution2088_CountFertilePyramidsInALand_Approach3 solution = new Solution2088_CountFertilePyramidsInALand_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[0,1,1,0],[1,1,1,1]]
        // Output: 2
        int[][] grid = new int[][]{{0, 1, 1, 0}, {1, 1, 1, 1}};
        int expected = 2;

        int actual = solution.countPyramids(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[1,1,1],[1,1,1]]
        // Output: 2
        int[][] grid = new int[][]{{1, 1, 1}, {1, 1, 1}};
        int expected = 2;

        int actual = solution.countPyramids(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  grid = [[1,1,1,1,0],[1,1,1,1,1],[1,1,1,1,1],[0,1,0,0,1]]
        // Output: 13
        int[][] grid = new int[][]{{1, 1, 1, 1, 0}, {1, 1, 1, 1, 1}, {1, 1, 1, 1, 1}, {0, 1, 0, 0, 1}};
        int expected = 13;

        int actual = solution.countPyramids(grid);

        assertEquals(expected, actual);
    }
}
