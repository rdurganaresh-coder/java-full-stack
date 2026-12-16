package leetcode.matrix.lc_0054_spiral_matrix.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0054_SpiralMatrix_Approach3}.
 * Problem: Spiral Matrix - https://leetcode.com/problems/spiral-matrix/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0054_SpiralMatrix_Approach3Test {

    private final Solution0054_SpiralMatrix_Approach3 solution = new Solution0054_SpiralMatrix_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  matrix = [[1,2,3],[4,5,6],[7,8,9]]
        // Output: [1,2,3,6,9,8,7,4,5]
        int[][] matrix = new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        List<Integer> expected = List.of(1, 2, 3, 6, 9, 8, 7, 4, 5);

        List<Integer> actual = solution.spiralOrder(matrix);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  matrix = [[1,2,3,4],[5,6,7,8],[9,10,11,12]]
        // Output: [1,2,3,4,8,12,11,10,9,5,6,7]
        int[][] matrix = new int[][]{{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}};
        List<Integer> expected = List.of(1, 2, 3, 4, 8, 12, 11, 10, 9, 5, 6, 7);

        List<Integer> actual = solution.spiralOrder(matrix);

        assertEquals(expected, actual);
    }
}
