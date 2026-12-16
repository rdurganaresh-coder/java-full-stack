package leetcode.dp.lc_3225_maximum_score_from_grid_operations.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3225_MaximumScoreFromGridOperations_Approach3}.
 * Problem: Maximum Score From Grid Operations - https://leetcode.com/problems/maximum-score-from-grid-operations/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3225_MaximumScoreFromGridOperations_Approach3Test {

    private final Solution3225_MaximumScoreFromGridOperations_Approach3 solution = new Solution3225_MaximumScoreFromGridOperations_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[0,0,0,0,0],[0,0,3,0,0],[0,1,0,0,0],[5,0,0,3,0],[0,0,0,0,2]]
        // Output: 11
        int[][] grid = new int[][]{{0, 0, 0, 0, 0}, {0, 0, 3, 0, 0}, {0, 1, 0, 0, 0}, {5, 0, 0, 3, 0}, {0, 0, 0, 0, 2}};
        long expected = 11L;

        long actual = solution.maximumScore(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[10,9,0,0,15],[7,1,0,8,0],[5,20,0,11,0],[0,0,0,1,2],[8,12,1,10,3]]
        // Output: 94
        int[][] grid = new int[][]{{10, 9, 0, 0, 15}, {7, 1, 0, 8, 0}, {5, 20, 0, 11, 0}, {0, 0, 0, 1, 2}, {8, 12, 1, 10, 3}};
        long expected = 94L;

        long actual = solution.maximumScore(grid);

        assertEquals(expected, actual);
    }
}
