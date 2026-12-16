package leetcode.matrix.lc_1314_matrix_block_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1314_MatrixBlockSum}.
 * Problem: Matrix Block Sum - https://leetcode.com/problems/matrix-block-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1314_MatrixBlockSumTest {

    private final Solution1314_MatrixBlockSum solution = new Solution1314_MatrixBlockSum();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  mat = [[1,2,3],[4,5,6],[7,8,9]], k = 1
        // Output: [[12,21,16],[27,45,33],[24,39,28]]
        int[][] mat = new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int k = 1;
        int[][] expected = new int[][]{{12, 21, 16}, {27, 45, 33}, {24, 39, 28}};

        int[][] actual = solution.matrixBlockSum(mat, k);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  mat = [[1,2,3],[4,5,6],[7,8,9]], k = 2
        // Output: [[45,45,45],[45,45,45],[45,45,45]]
        int[][] mat = new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int k = 2;
        int[][] expected = new int[][]{{45, 45, 45}, {45, 45, 45}, {45, 45, 45}};

        int[][] actual = solution.matrixBlockSum(mat, k);

        assertArrayEquals(expected, actual);
    }
}
