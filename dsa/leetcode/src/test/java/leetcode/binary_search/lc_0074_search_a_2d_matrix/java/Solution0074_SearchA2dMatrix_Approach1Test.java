package leetcode.binary_search.lc_0074_search_a_2d_matrix.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0074_SearchA2dMatrix_Approach1}.
 * Problem: Search a 2D Matrix - https://leetcode.com/problems/search-a-2d-matrix/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0074_SearchA2dMatrix_Approach1Test {

    private final Solution0074_SearchA2dMatrix_Approach1 solution = new Solution0074_SearchA2dMatrix_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  matrix = [[1,3,5,7],[10,11,16,20],[23,30,34,60]], target = 3
        // Output: true
        int[][] matrix = new int[][]{{1, 3, 5, 7}, {10, 11, 16, 20}, {23, 30, 34, 60}};
        int target = 3;
        boolean expected = true;

        boolean actual = solution.searchMatrix(matrix, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  matrix = [[1,3,5,7],[10,11,16,20],[23,30,34,60]], target = 13
        // Output: false
        int[][] matrix = new int[][]{{1, 3, 5, 7}, {10, 11, 16, 20}, {23, 30, 34, 60}};
        int target = 13;
        boolean expected = false;

        boolean actual = solution.searchMatrix(matrix, target);

        assertEquals(expected, actual);
    }
}
