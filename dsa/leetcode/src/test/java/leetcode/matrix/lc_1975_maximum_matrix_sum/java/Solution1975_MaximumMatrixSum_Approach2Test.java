package leetcode.matrix.lc_1975_maximum_matrix_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1975_MaximumMatrixSum_Approach2}.
 * Problem: Maximum Matrix Sum - https://leetcode.com/problems/maximum-matrix-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1975_MaximumMatrixSum_Approach2Test {

    private final Solution1975_MaximumMatrixSum_Approach2 solution = new Solution1975_MaximumMatrixSum_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  matrix = [[1,-1],[-1,1]]
        // Output: 4
        int[][] matrix = new int[][]{{1, -1}, {-1, 1}};
        long expected = 4L;

        long actual = solution.maxMatrixSum(matrix);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  matrix = [[1,2,3],[-1,-2,-3],[1,2,3]]
        // Output: 16
        int[][] matrix = new int[][]{{1, 2, 3}, {-1, -2, -3}, {1, 2, 3}};
        long expected = 16L;

        long actual = solution.maxMatrixSum(matrix);

        assertEquals(expected, actual);
    }
}
