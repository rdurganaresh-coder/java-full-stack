package leetcode.binary_search.lc_0240_search_a_2d_matrix_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0240_SearchA2dMatrixIi}.
 * Problem: Search a 2D Matrix II - https://leetcode.com/problems/search-a-2d-matrix-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0240_SearchA2dMatrixIiTest {

    private final Solution0240_SearchA2dMatrixIi solution = new Solution0240_SearchA2dMatrixIi();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  matrix = [[1,4,7,11,15],[2,5,8,12,19],[3,6,9,16,22],[10,13,14,17,24],[18,21,23,26,30]], target = 5
        // Output: true
        int[][] matrix = new int[][]{{1, 4, 7, 11, 15}, {2, 5, 8, 12, 19}, {3, 6, 9, 16, 22}, {10, 13, 14, 17, 24}, {18, 21, 23, 26, 30}};
        int target = 5;
        boolean expected = true;

        boolean actual = solution.searchMatrix(matrix, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  matrix = [[1,4,7,11,15],[2,5,8,12,19],[3,6,9,16,22],[10,13,14,17,24],[18,21,23,26,30]], target = 20
        // Output: false
        int[][] matrix = new int[][]{{1, 4, 7, 11, 15}, {2, 5, 8, 12, 19}, {3, 6, 9, 16, 22}, {10, 13, 14, 17, 24}, {18, 21, 23, 26, 30}};
        int target = 20;
        boolean expected = false;

        boolean actual = solution.searchMatrix(matrix, target);

        assertEquals(expected, actual);
    }
}
