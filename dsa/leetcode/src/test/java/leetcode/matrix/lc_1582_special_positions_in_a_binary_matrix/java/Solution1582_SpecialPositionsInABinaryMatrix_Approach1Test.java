package leetcode.matrix.lc_1582_special_positions_in_a_binary_matrix.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1582_SpecialPositionsInABinaryMatrix_Approach1}.
 * Problem: Special Positions in a Binary Matrix - https://leetcode.com/problems/special-positions-in-a-binary-matrix/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1582_SpecialPositionsInABinaryMatrix_Approach1Test {

    private final Solution1582_SpecialPositionsInABinaryMatrix_Approach1 solution = new Solution1582_SpecialPositionsInABinaryMatrix_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  mat = [[1,0,0],[0,0,1],[1,0,0]]
        // Output: 1
        int[][] mat = new int[][]{{1, 0, 0}, {0, 0, 1}, {1, 0, 0}};
        int expected = 1;

        int actual = solution.numSpecial(mat);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  mat = [[1,0,0],[0,1,0],[0,0,1]]
        // Output: 3
        int[][] mat = new int[][]{{1, 0, 0}, {0, 1, 0}, {0, 0, 1}};
        int expected = 3;

        int actual = solution.numSpecial(mat);

        assertEquals(expected, actual);
    }
}
