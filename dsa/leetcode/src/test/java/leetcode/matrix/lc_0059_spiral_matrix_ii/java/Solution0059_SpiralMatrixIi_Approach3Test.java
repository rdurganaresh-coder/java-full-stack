package leetcode.matrix.lc_0059_spiral_matrix_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0059_SpiralMatrixIi_Approach3}.
 * Problem: Spiral Matrix II - https://leetcode.com/problems/spiral-matrix-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0059_SpiralMatrixIi_Approach3Test {

    private final Solution0059_SpiralMatrixIi_Approach3 solution = new Solution0059_SpiralMatrixIi_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3
        // Output: [[1,2,3],[8,9,4],[7,6,5]]
        int n = 3;
        int[][] expected = new int[][]{{1, 2, 3}, {8, 9, 4}, {7, 6, 5}};

        int[][] actual = solution.generateMatrix(n);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 1
        // Output: [[1]]
        int n = 1;
        int[][] expected = new int[][]{{1}};

        int[][] actual = solution.generateMatrix(n);

        assertArrayEquals(expected, actual);
    }
}
