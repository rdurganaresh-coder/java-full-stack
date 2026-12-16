package leetcode.backtracking.lc_0980_unique_paths_iii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0980_UniquePathsIii}.
 * Problem: Unique Paths III - https://leetcode.com/problems/unique-paths-iii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0980_UniquePathsIiiTest {

    private final Solution0980_UniquePathsIii solution = new Solution0980_UniquePathsIii();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[1,0,0,0],[0,0,0,0],[0,0,2,-1]]
        // Output: 2
        int[][] grid = new int[][]{{1, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 2, -1}};
        int expected = 2;

        int actual = solution.uniquePathsIII(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[1,0,0,0],[0,0,0,0],[0,0,0,2]]
        // Output: 4
        int[][] grid = new int[][]{{1, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 2}};
        int expected = 4;

        int actual = solution.uniquePathsIII(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  grid = [[0,1],[2,0]]
        // Output: 0
        int[][] grid = new int[][]{{0, 1}, {2, 0}};
        int expected = 0;

        int actual = solution.uniquePathsIII(grid);

        assertEquals(expected, actual);
    }
}
