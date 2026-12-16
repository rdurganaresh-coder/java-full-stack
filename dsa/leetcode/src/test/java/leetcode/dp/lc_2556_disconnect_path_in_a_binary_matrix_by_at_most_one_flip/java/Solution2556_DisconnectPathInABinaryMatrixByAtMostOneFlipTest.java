package leetcode.dp.lc_2556_disconnect_path_in_a_binary_matrix_by_at_most_one_flip.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2556_DisconnectPathInABinaryMatrixByAtMostOneFlip}.
 * Problem: Disconnect Path in a Binary Matrix by at Most One Flip - https://leetcode.com/problems/disconnect-path-in-a-binary-matrix-by-at-most-one-flip/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2556_DisconnectPathInABinaryMatrixByAtMostOneFlipTest {

    private final Solution2556_DisconnectPathInABinaryMatrixByAtMostOneFlip solution = new Solution2556_DisconnectPathInABinaryMatrixByAtMostOneFlip();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[1,1,1],[1,0,0],[1,1,1]]
        // Output: true
        int[][] grid = new int[][]{{1, 1, 1}, {1, 0, 0}, {1, 1, 1}};
        boolean expected = true;

        boolean actual = solution.isPossibleToCutPath(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[1,1,1],[1,0,1],[1,1,1]]
        // Output: false
        int[][] grid = new int[][]{{1, 1, 1}, {1, 0, 1}, {1, 1, 1}};
        boolean expected = false;

        boolean actual = solution.isPossibleToCutPath(grid);

        assertEquals(expected, actual);
    }
}
