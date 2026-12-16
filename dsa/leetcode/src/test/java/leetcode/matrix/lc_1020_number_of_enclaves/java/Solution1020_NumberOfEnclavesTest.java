package leetcode.matrix.lc_1020_number_of_enclaves.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1020_NumberOfEnclaves}.
 * Problem: Number of Enclaves - https://leetcode.com/problems/number-of-enclaves/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1020_NumberOfEnclavesTest {

    private final Solution1020_NumberOfEnclaves solution = new Solution1020_NumberOfEnclaves();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[0,0,0,0],[1,0,1,0],[0,1,1,0],[0,0,0,0]]
        // Output: 3
        int[][] board = new int[][]{{0, 0, 0, 0}, {1, 0, 1, 0}, {0, 1, 1, 0}, {0, 0, 0, 0}};
        int expected = 3;

        int actual = solution.numEnclaves(board);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[0,1,1,0],[0,0,1,0],[0,0,1,0],[0,0,0,0]]
        // Output: 0
        int[][] board = new int[][]{{0, 1, 1, 0}, {0, 0, 1, 0}, {0, 0, 1, 0}, {0, 0, 0, 0}};
        int expected = 0;

        int actual = solution.numEnclaves(board);

        assertEquals(expected, actual);
    }
}
