package leetcode.matrix.lc_0827_making_a_large_island.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0827_MakingALargeIsland_Approach3}.
 * Problem: Making A Large Island - https://leetcode.com/problems/making-a-large-island/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0827_MakingALargeIsland_Approach3Test {

    private final Solution0827_MakingALargeIsland_Approach3 solution = new Solution0827_MakingALargeIsland_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[1,0],[0,1]]
        // Output: 3
        int[][] grid = new int[][]{{1, 0}, {0, 1}};
        int expected = 3;

        int actual = solution.largestIsland(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[1,1],[1,0]]
        // Output: 4
        int[][] grid = new int[][]{{1, 1}, {1, 0}};
        int expected = 4;

        int actual = solution.largestIsland(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  grid = [[1,1],[1,1]]
        // Output: 4
        int[][] grid = new int[][]{{1, 1}, {1, 1}};
        int expected = 4;

        int actual = solution.largestIsland(grid);

        assertEquals(expected, actual);
    }
}
