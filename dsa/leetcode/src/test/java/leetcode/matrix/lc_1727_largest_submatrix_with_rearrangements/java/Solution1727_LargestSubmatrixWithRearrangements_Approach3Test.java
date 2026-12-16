package leetcode.matrix.lc_1727_largest_submatrix_with_rearrangements.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1727_LargestSubmatrixWithRearrangements_Approach3}.
 * Problem: Largest Submatrix With Rearrangements - https://leetcode.com/problems/largest-submatrix-with-rearrangements/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution1727_LargestSubmatrixWithRearrangements_Approach3Test {

    private final Solution1727_LargestSubmatrixWithRearrangements_Approach3 solution = new Solution1727_LargestSubmatrixWithRearrangements_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  matrix = [[0,0,1],[1,1,1],[1,0,1]]
        // Output: 4
        int[][] matrix = new int[][]{{0, 0, 1}, {1, 1, 1}, {1, 0, 1}};
        int expected = 4;

        int actual = solution.largestSubmatrix(matrix);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  matrix = [[1,0,1,0,1]]
        // Output: 3
        int[][] matrix = new int[][]{{1, 0, 1, 0, 1}};
        int expected = 3;

        int actual = solution.largestSubmatrix(matrix);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  matrix = [[1,1,0],[1,0,1]]
        // Output: 2
        int[][] matrix = new int[][]{{1, 1, 0}, {1, 0, 1}};
        int expected = 2;

        int actual = solution.largestSubmatrix(matrix);

        assertEquals(expected, actual);
    }
}
