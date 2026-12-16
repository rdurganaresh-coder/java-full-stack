package leetcode.matrix.lc_1253_reconstruct_a_2_row_binary_matrix.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1253_ReconstructA2RowBinaryMatrix}.
 * Problem: Reconstruct a 2-Row Binary Matrix - https://leetcode.com/problems/reconstruct-a-2-row-binary-matrix/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution1253_ReconstructA2RowBinaryMatrixTest {

    private final Solution1253_ReconstructA2RowBinaryMatrix solution = new Solution1253_ReconstructA2RowBinaryMatrix();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  upper = 2, lower = 1, colsum = [1,1,1]
        // Output: [[1,1,0],[0,0,1]]
        int upper = 2;
        int lower = 1;
        int[] colsum = new int[]{1, 1, 1};
        List<List<Integer>> expected = List.of(List.of(1, 1, 0), List.of(0, 0, 1));

        List<List<Integer>> actual = solution.reconstructMatrix(upper, lower, colsum);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  upper = 2, lower = 3, colsum = [2,2,1,1]
        // Output: []
        int upper = 2;
        int lower = 3;
        int[] colsum = new int[]{2, 2, 1, 1};
        List<List<Integer>> expected = List.of();

        List<List<Integer>> actual = solution.reconstructMatrix(upper, lower, colsum);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  upper = 5, lower = 5, colsum = [2,1,2,0,1,0,1,2,0,1]
        // Output: [[1,1,1,0,1,0,0,1,0,0],[1,0,1,0,0,0,1,1,0,1]]
        int upper = 5;
        int lower = 5;
        int[] colsum = new int[]{2, 1, 2, 0, 1, 0, 1, 2, 0, 1};
        List<List<Integer>> expected = List.of(List.of(1, 1, 1, 0, 1, 0, 0, 1, 0, 0), List.of(1, 0, 1, 0, 0, 0, 1, 1, 0, 1));

        List<List<Integer>> actual = solution.reconstructMatrix(upper, lower, colsum);

        assertEquals(expected, actual);
    }
}
