package leetcode.matrix.lc_1886_determine_whether_matrix_can_be_obtained_by_rotation.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1886_DetermineWhetherMatrixCanBeObtainedByRotation_Approach1}.
 * Problem: Determine Whether Matrix Can Be Obtained By Rotation - https://leetcode.com/problems/determine-whether-matrix-can-be-obtained-by-rotation/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1886_DetermineWhetherMatrixCanBeObtainedByRotation_Approach1Test {

    private final Solution1886_DetermineWhetherMatrixCanBeObtainedByRotation_Approach1 solution = new Solution1886_DetermineWhetherMatrixCanBeObtainedByRotation_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  mat = [[0,1],[1,0]], target = [[1,0],[0,1]]
        // Output: true
        int[][] mat = new int[][]{{0, 1}, {1, 0}};
        int[][] target = new int[][]{{1, 0}, {0, 1}};
        boolean expected = true;

        boolean actual = solution.findRotation(mat, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  mat = [[0,1],[1,1]], target = [[1,0],[0,1]]
        // Output: false
        int[][] mat = new int[][]{{0, 1}, {1, 1}};
        int[][] target = new int[][]{{1, 0}, {0, 1}};
        boolean expected = false;

        boolean actual = solution.findRotation(mat, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  mat = [[0,0,0],[0,1,0],[1,1,1]], target = [[1,1,1],[0,1,0],[0,0,0]]
        // Output: true
        int[][] mat = new int[][]{{0, 0, 0}, {0, 1, 0}, {1, 1, 1}};
        int[][] target = new int[][]{{1, 1, 1}, {0, 1, 0}, {0, 0, 0}};
        boolean expected = true;

        boolean actual = solution.findRotation(mat, target);

        assertEquals(expected, actual);
    }
}
