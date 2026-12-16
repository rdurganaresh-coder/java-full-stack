package leetcode.matrix.lc_0766_toeplitz_matrix.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0766_ToeplitzMatrix}.
 * Problem: Toeplitz Matrix - https://leetcode.com/problems/toeplitz-matrix/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0766_ToeplitzMatrixTest {

    private final Solution0766_ToeplitzMatrix solution = new Solution0766_ToeplitzMatrix();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  matrix = [[1,2,3,4],[5,1,2,3],[9,5,1,2]]
        // Output: true
        int[][] matrix = new int[][]{{1, 2, 3, 4}, {5, 1, 2, 3}, {9, 5, 1, 2}};
        boolean expected = true;

        boolean actual = solution.isToeplitzMatrix(matrix);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  matrix = [[1,2],[2,2]]
        // Output: false
        int[][] matrix = new int[][]{{1, 2}, {2, 2}};
        boolean expected = false;

        boolean actual = solution.isToeplitzMatrix(matrix);

        assertEquals(expected, actual);
    }
}
