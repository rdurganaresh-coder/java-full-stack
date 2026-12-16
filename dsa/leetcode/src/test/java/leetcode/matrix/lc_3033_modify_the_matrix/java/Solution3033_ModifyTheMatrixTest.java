package leetcode.matrix.lc_3033_modify_the_matrix.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3033_ModifyTheMatrix}.
 * Problem: Modify the Matrix - https://leetcode.com/problems/modify-the-matrix/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3033_ModifyTheMatrixTest {

    private final Solution3033_ModifyTheMatrix solution = new Solution3033_ModifyTheMatrix();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  matrix = [[1,2,-1],[4,-1,6],[7,8,9]]
        // Output: [[1,2,9],[4,8,6],[7,8,9]]
        int[][] matrix = new int[][]{{1, 2, -1}, {4, -1, 6}, {7, 8, 9}};
        int[][] expected = new int[][]{{1, 2, 9}, {4, 8, 6}, {7, 8, 9}};

        int[][] actual = solution.modifiedMatrix(matrix);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  matrix = [[3,-1],[5,2]]
        // Output: [[3,2],[5,2]]
        int[][] matrix = new int[][]{{3, -1}, {5, 2}};
        int[][] expected = new int[][]{{3, 2}, {5, 2}};

        int[][] actual = solution.modifiedMatrix(matrix);

        assertArrayEquals(expected, actual);
    }
}
