package leetcode.matrix.lc_0566_reshape_the_matrix.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0566_ReshapeTheMatrix}.
 * Problem: Reshape the Matrix - https://leetcode.com/problems/reshape-the-matrix/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0566_ReshapeTheMatrixTest {

    private final Solution0566_ReshapeTheMatrix solution = new Solution0566_ReshapeTheMatrix();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  mat = [[1,2],[3,4]], r = 1, c = 4
        // Output: [[1,2,3,4]]
        int[][] mat = new int[][]{{1, 2}, {3, 4}};
        int r = 1;
        int c = 4;
        int[][] expected = new int[][]{{1, 2, 3, 4}};

        int[][] actual = solution.matrixReshape(mat, r, c);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  mat = [[1,2],[3,4]], r = 2, c = 4
        // Output: [[1,2],[3,4]]
        int[][] mat = new int[][]{{1, 2}, {3, 4}};
        int r = 2;
        int c = 4;
        int[][] expected = new int[][]{{1, 2}, {3, 4}};

        int[][] actual = solution.matrixReshape(mat, r, c);

        assertArrayEquals(expected, actual);
    }
}
