package leetcode.dp.lc_0542_01_matrix.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0542_Problem01Matrix}.
 * Problem: 01 Matrix - https://leetcode.com/problems/01-matrix/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0542_Problem01MatrixTest {

    private final Solution0542_Problem01Matrix solution = new Solution0542_Problem01Matrix();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  mat = [[0,0,0],[0,1,0],[0,0,0]]
        // Output: [[0,0,0],[0,1,0],[0,0,0]]
        int[][] mat = new int[][]{{0, 0, 0}, {0, 1, 0}, {0, 0, 0}};
        int[][] expected = new int[][]{{0, 0, 0}, {0, 1, 0}, {0, 0, 0}};

        int[][] actual = solution.updateMatrix(mat);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  mat = [[0,0,0],[0,1,0],[1,1,1]]
        // Output: [[0,0,0],[0,1,0],[1,2,1]]
        int[][] mat = new int[][]{{0, 0, 0}, {0, 1, 0}, {1, 1, 1}};
        int[][] expected = new int[][]{{0, 0, 0}, {0, 1, 0}, {1, 2, 1}};

        int[][] actual = solution.updateMatrix(mat);

        assertArrayEquals(expected, actual);
    }
}
