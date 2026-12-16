package leetcode.matrix.lc_0934_shortest_bridge.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0934_ShortestBridge_Approach3}.
 * Problem: Shortest Bridge - https://leetcode.com/problems/shortest-bridge/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0934_ShortestBridge_Approach3Test {

    private final Solution0934_ShortestBridge_Approach3 solution = new Solution0934_ShortestBridge_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[0,1],[1,0]]
        // Output: 1
        int[][] grid = new int[][]{{0, 1}, {1, 0}};
        int expected = 1;

        int actual = solution.shortestBridge(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[0,1,0],[0,0,0],[0,0,1]]
        // Output: 2
        int[][] grid = new int[][]{{0, 1, 0}, {0, 0, 0}, {0, 0, 1}};
        int expected = 2;

        int actual = solution.shortestBridge(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  grid = [[1,1,1,1,1],[1,0,0,0,1],[1,0,1,0,1],[1,0,0,0,1],[1,1,1,1,1]]
        // Output: 1
        int[][] grid = new int[][]{{1, 1, 1, 1, 1}, {1, 0, 0, 0, 1}, {1, 0, 1, 0, 1}, {1, 0, 0, 0, 1}, {1, 1, 1, 1, 1}};
        int expected = 1;

        int actual = solution.shortestBridge(grid);

        assertEquals(expected, actual);
    }
}
