package leetcode.matrix.lc_1072_flip_columns_for_maximum_number_of_equal_rows.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1072_FlipColumnsForMaximumNumberOfEqualRows_Approach2}.
 * Problem: Flip Columns For Maximum Number of Equal Rows - https://leetcode.com/problems/flip-columns-for-maximum-number-of-equal-rows/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1072_FlipColumnsForMaximumNumberOfEqualRows_Approach2Test {

    private final Solution1072_FlipColumnsForMaximumNumberOfEqualRows_Approach2 solution = new Solution1072_FlipColumnsForMaximumNumberOfEqualRows_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  matrix = [[0,1],[1,1]]
        // Output: 1
        int[][] matrix = new int[][]{{0, 1}, {1, 1}};
        int expected = 1;

        int actual = solution.maxEqualRowsAfterFlips(matrix);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  matrix = [[0,1],[1,0]]
        // Output: 2
        int[][] matrix = new int[][]{{0, 1}, {1, 0}};
        int expected = 2;

        int actual = solution.maxEqualRowsAfterFlips(matrix);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  matrix = [[0,0,0],[0,0,1],[1,1,0]]
        // Output: 2
        int[][] matrix = new int[][]{{0, 0, 0}, {0, 0, 1}, {1, 1, 0}};
        int expected = 2;

        int actual = solution.maxEqualRowsAfterFlips(matrix);

        assertEquals(expected, actual);
    }
}
