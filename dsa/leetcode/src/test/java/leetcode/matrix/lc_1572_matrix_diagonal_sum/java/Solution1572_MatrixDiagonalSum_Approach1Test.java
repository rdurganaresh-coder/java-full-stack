package leetcode.matrix.lc_1572_matrix_diagonal_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1572_MatrixDiagonalSum_Approach1}.
 * Problem: Matrix Diagonal Sum - https://leetcode.com/problems/matrix-diagonal-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1572_MatrixDiagonalSum_Approach1Test {

    private final Solution1572_MatrixDiagonalSum_Approach1 solution = new Solution1572_MatrixDiagonalSum_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  mat = [[5]]
        // Output: 5
        int[][] mat = new int[][]{{5}};
        int expected = 5;

        int actual = solution.diagonalSum(mat);

        assertEquals(expected, actual);
    }
}
