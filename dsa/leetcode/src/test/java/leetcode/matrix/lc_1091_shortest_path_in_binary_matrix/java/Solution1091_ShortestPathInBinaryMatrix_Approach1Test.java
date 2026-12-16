package leetcode.matrix.lc_1091_shortest_path_in_binary_matrix.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1091_ShortestPathInBinaryMatrix_Approach1}.
 * Problem: Shortest Path in Binary Matrix - https://leetcode.com/problems/shortest-path-in-binary-matrix/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1091_ShortestPathInBinaryMatrix_Approach1Test {

    private final Solution1091_ShortestPathInBinaryMatrix_Approach1 solution = new Solution1091_ShortestPathInBinaryMatrix_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[0,1],[1,0]]
        // Output: 2
        int[][] grid = new int[][]{{0, 1}, {1, 0}};
        int expected = 2;

        int actual = solution.shortestPathBinaryMatrix(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[0,0,0],[1,1,0],[1,1,0]]
        // Output: 4
        int[][] grid = new int[][]{{0, 0, 0}, {1, 1, 0}, {1, 1, 0}};
        int expected = 4;

        int actual = solution.shortestPathBinaryMatrix(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  grid = [[1,0,0],[1,1,0],[1,1,0]]
        // Output: -1
        int[][] grid = new int[][]{{1, 0, 0}, {1, 1, 0}, {1, 1, 0}};
        int expected = -1;

        int actual = solution.shortestPathBinaryMatrix(grid);

        assertEquals(expected, actual);
    }
}
