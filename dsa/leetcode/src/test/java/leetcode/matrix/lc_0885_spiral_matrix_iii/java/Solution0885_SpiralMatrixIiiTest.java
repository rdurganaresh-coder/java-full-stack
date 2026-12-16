package leetcode.matrix.lc_0885_spiral_matrix_iii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0885_SpiralMatrixIii}.
 * Problem: Spiral Matrix III - https://leetcode.com/problems/spiral-matrix-iii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0885_SpiralMatrixIiiTest {

    private final Solution0885_SpiralMatrixIii solution = new Solution0885_SpiralMatrixIii();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  rows = 1, cols = 4, rStart = 0, cStart = 0
        // Output: [[0,0],[0,1],[0,2],[0,3]]
        int rows = 1;
        int cols = 4;
        int rStart = 0;
        int cStart = 0;
        int[][] expected = new int[][]{{0, 0}, {0, 1}, {0, 2}, {0, 3}};

        int[][] actual = solution.spiralMatrixIII(rows, cols, rStart, cStart);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  rows = 5, cols = 6, rStart = 1, cStart = 4
        // Output: [[1,4],[1,5],[2,5],[2,4],[2,3],[1,3],[0,3],[0,4],[0,5],[3,5],[3,4],[3,3],[3,2],[2,2],[1,2],[0,2],[4,5],[4,4],[4,3],[4,2],[4,1],[3,1],[2,1],[1,1],[0,1],[4,0],[3,0],[2,0],[1,0],[0,0]]
        int rows = 5;
        int cols = 6;
        int rStart = 1;
        int cStart = 4;
        int[][] expected = new int[][]{{1, 4}, {1, 5}, {2, 5}, {2, 4}, {2, 3}, {1, 3}, {0, 3}, {0, 4}, {0, 5}, {3, 5}, {3, 4}, {3, 3}, {3, 2}, {2, 2}, {1, 2}, {0, 2}, {4, 5}, {4, 4}, {4, 3}, {4, 2}, {4, 1}, {3, 1}, {2, 1}, {1, 1}, {0, 1}, {4, 0}, {3, 0}, {2, 0}, {1, 0}, {0, 0}};

        int[][] actual = solution.spiralMatrixIII(rows, cols, rStart, cStart);

        assertArrayEquals(expected, actual);
    }
}
