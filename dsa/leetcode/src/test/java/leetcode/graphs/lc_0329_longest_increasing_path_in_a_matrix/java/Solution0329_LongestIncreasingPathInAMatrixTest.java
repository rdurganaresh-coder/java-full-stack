package leetcode.graphs.lc_0329_longest_increasing_path_in_a_matrix.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0329_LongestIncreasingPathInAMatrix}.
 * Problem: Longest Increasing Path in a Matrix - https://leetcode.com/problems/longest-increasing-path-in-a-matrix/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0329_LongestIncreasingPathInAMatrixTest {

    private final Solution0329_LongestIncreasingPathInAMatrix solution = new Solution0329_LongestIncreasingPathInAMatrix();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  matrix = [[9,9,4],[6,6,8],[2,1,1]]
        // Output: 4
        int[][] matrix = new int[][]{{9, 9, 4}, {6, 6, 8}, {2, 1, 1}};
        int expected = 4;

        int actual = solution.longestIncreasingPath(matrix);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  matrix = [[3,4,5],[3,2,6],[2,2,1]]
        // Output: 4
        int[][] matrix = new int[][]{{3, 4, 5}, {3, 2, 6}, {2, 2, 1}};
        int expected = 4;

        int actual = solution.longestIncreasingPath(matrix);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  matrix = [[1]]
        // Output: 1
        int[][] matrix = new int[][]{{1}};
        int expected = 1;

        int actual = solution.longestIncreasingPath(matrix);

        assertEquals(expected, actual);
    }
}
