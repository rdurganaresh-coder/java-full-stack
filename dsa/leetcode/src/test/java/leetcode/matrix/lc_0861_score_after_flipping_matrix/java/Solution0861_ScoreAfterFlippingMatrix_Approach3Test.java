package leetcode.matrix.lc_0861_score_after_flipping_matrix.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0861_ScoreAfterFlippingMatrix_Approach3}.
 * Problem: Score After Flipping Matrix - https://leetcode.com/problems/score-after-flipping-matrix/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0861_ScoreAfterFlippingMatrix_Approach3Test {

    private final Solution0861_ScoreAfterFlippingMatrix_Approach3 solution = new Solution0861_ScoreAfterFlippingMatrix_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[0,0,1,1],[1,0,1,0],[1,1,0,0]]
        // Output: 39
        int[][] grid = new int[][]{{0, 0, 1, 1}, {1, 0, 1, 0}, {1, 1, 0, 0}};
        int expected = 39;

        int actual = solution.matrixScore(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[0]]
        // Output: 1
        int[][] grid = new int[][]{{0}};
        int expected = 1;

        int actual = solution.matrixScore(grid);

        assertEquals(expected, actual);
    }
}
