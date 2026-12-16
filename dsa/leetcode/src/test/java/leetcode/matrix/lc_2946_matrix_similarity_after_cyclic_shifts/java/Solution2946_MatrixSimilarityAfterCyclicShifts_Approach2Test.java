package leetcode.matrix.lc_2946_matrix_similarity_after_cyclic_shifts.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2946_MatrixSimilarityAfterCyclicShifts_Approach2}.
 * Problem: Matrix Similarity After Cyclic Shifts - https://leetcode.com/problems/matrix-similarity-after-cyclic-shifts/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2946_MatrixSimilarityAfterCyclicShifts_Approach2Test {

    private final Solution2946_MatrixSimilarityAfterCyclicShifts_Approach2 solution = new Solution2946_MatrixSimilarityAfterCyclicShifts_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  mat = [[1,2,3],[4,5,6],[7,8,9]], k = 4
        // Output: false
        int[][] mat = new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int k = 4;
        boolean expected = false;

        boolean actual = solution.areSimilar(mat, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  mat = [[1,2,1,2],[5,5,5,5],[6,3,6,3]], k = 2
        // Output: true
        int[][] mat = new int[][]{{1, 2, 1, 2}, {5, 5, 5, 5}, {6, 3, 6, 3}};
        int k = 2;
        boolean expected = true;

        boolean actual = solution.areSimilar(mat, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  mat = [[2,2],[2,2]], k = 3
        // Output: true
        int[][] mat = new int[][]{{2, 2}, {2, 2}};
        int k = 3;
        boolean expected = true;

        boolean actual = solution.areSimilar(mat, k);

        assertEquals(expected, actual);
    }
}
