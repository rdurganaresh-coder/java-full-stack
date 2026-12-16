package leetcode.matrix.lc_0867_transpose_matrix.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0867_TransposeMatrix_Approach2}.
 * Problem: Transpose Matrix - https://leetcode.com/problems/transpose-matrix/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0867_TransposeMatrix_Approach2Test {

    private final Solution0867_TransposeMatrix_Approach2 solution = new Solution0867_TransposeMatrix_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  matrix = [[1,2,3],[4,5,6],[7,8,9]]
        // Output: [[1,4,7],[2,5,8],[3,6,9]]
        int[][] matrix = new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int[][] expected = new int[][]{{1, 4, 7}, {2, 5, 8}, {3, 6, 9}};

        int[][] actual = solution.transpose(matrix);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  matrix = [[1,2,3],[4,5,6]]
        // Output: [[1,4],[2,5],[3,6]]
        int[][] matrix = new int[][]{{1, 2, 3}, {4, 5, 6}};
        int[][] expected = new int[][]{{1, 4}, {2, 5}, {3, 6}};

        int[][] actual = solution.transpose(matrix);

        assertArrayEquals(expected, actual);
    }
}
