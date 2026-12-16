package leetcode.backtracking.lc_1219_path_with_maximum_gold.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1219_PathWithMaximumGold_Approach1}.
 * Problem: Path with Maximum Gold - https://leetcode.com/problems/path-with-maximum-gold/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1219_PathWithMaximumGold_Approach1Test {

    private final Solution1219_PathWithMaximumGold_Approach1 solution = new Solution1219_PathWithMaximumGold_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[0,6,0],[5,8,7],[0,9,0]]
        // Output: 24
        int[][] grid = new int[][]{{0, 6, 0}, {5, 8, 7}, {0, 9, 0}};
        int expected = 24;

        int actual = solution.getMaximumGold(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[1,0,7],[2,0,6],[3,4,5],[0,3,0],[9,0,20]]
        // Output: 28
        int[][] grid = new int[][]{{1, 0, 7}, {2, 0, 6}, {3, 4, 5}, {0, 3, 0}, {9, 0, 20}};
        int expected = 28;

        int actual = solution.getMaximumGold(grid);

        assertEquals(expected, actual);
    }
}
