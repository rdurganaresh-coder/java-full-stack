package leetcode.binary_search.lc_2258_escape_the_spreading_fire.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2258_EscapeTheSpreadingFire}.
 * Problem: Escape the Spreading Fire - https://leetcode.com/problems/escape-the-spreading-fire/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2258_EscapeTheSpreadingFireTest {

    private final Solution2258_EscapeTheSpreadingFire solution = new Solution2258_EscapeTheSpreadingFire();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[0,2,0,0,0,0,0],[0,0,0,2,2,1,0],[0,2,0,0,1,2,0],[0,0,2,2,2,0,2],[0,0,0,0,0,0,0]]
        // Output: 3
        int[][] grid = new int[][]{{0, 2, 0, 0, 0, 0, 0}, {0, 0, 0, 2, 2, 1, 0}, {0, 2, 0, 0, 1, 2, 0}, {0, 0, 2, 2, 2, 0, 2}, {0, 0, 0, 0, 0, 0, 0}};
        int expected = 3;

        int actual = solution.maximumMinutes(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[0,0,0,0],[0,1,2,0],[0,2,0,0]]
        // Output: -1
        int[][] grid = new int[][]{{0, 0, 0, 0}, {0, 1, 2, 0}, {0, 2, 0, 0}};
        int expected = -1;

        int actual = solution.maximumMinutes(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  grid = [[0,0,0],[2,2,0],[1,2,0]]
        // Output: 1000000000
        int[][] grid = new int[][]{{0, 0, 0}, {2, 2, 0}, {1, 2, 0}};
        int expected = 1000000000;

        int actual = solution.maximumMinutes(grid);

        assertEquals(expected, actual);
    }
}
