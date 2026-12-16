package leetcode.matrix.lc_1284_minimum_number_of_flips_to_convert_binary_matrix_to_zero_matri.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1284_MinimumNumberOfFlipsToConvertBinaryMatrixToZeroMatrix_Approach2}.
 * Problem: Minimum Number of Flips to Convert Binary Matrix to Zero Matrix - https://leetcode.com/problems/minimum-number-of-flips-to-convert-binary-matrix-to-zero-matrix/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1284_MinimumNumberOfFlipsToConvertBinaryMatrixToZeroMatrix_Approach2Test {

    private final Solution1284_MinimumNumberOfFlipsToConvertBinaryMatrixToZeroMatrix_Approach2 solution = new Solution1284_MinimumNumberOfFlipsToConvertBinaryMatrixToZeroMatrix_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  mat = [[0,0],[0,1]]
        // Output: 3
        int[][] mat = new int[][]{{0, 0}, {0, 1}};
        int expected = 3;

        int actual = solution.minFlips(mat);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  mat = [[0]]
        // Output: 0
        int[][] mat = new int[][]{{0}};
        int expected = 0;

        int actual = solution.minFlips(mat);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  mat = [[1,0,0],[1,0,0]]
        // Output: -1
        int[][] mat = new int[][]{{1, 0, 0}, {1, 0, 0}};
        int expected = -1;

        int actual = solution.minFlips(mat);

        assertEquals(expected, actual);
    }
}
