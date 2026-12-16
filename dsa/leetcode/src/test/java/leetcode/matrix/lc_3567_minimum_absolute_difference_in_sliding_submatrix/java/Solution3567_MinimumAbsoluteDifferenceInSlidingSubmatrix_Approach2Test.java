package leetcode.matrix.lc_3567_minimum_absolute_difference_in_sliding_submatrix.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3567_MinimumAbsoluteDifferenceInSlidingSubmatrix_Approach2}.
 * Problem: Minimum Absolute Difference in Sliding Submatrix - https://leetcode.com/problems/minimum-absolute-difference-in-sliding-submatrix/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3567_MinimumAbsoluteDifferenceInSlidingSubmatrix_Approach2Test {

    private final Solution3567_MinimumAbsoluteDifferenceInSlidingSubmatrix_Approach2 solution = new Solution3567_MinimumAbsoluteDifferenceInSlidingSubmatrix_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[1,8],[3,-2]], k = 2
        // Output: [[2]]
        int[][] grid = new int[][]{{1, 8}, {3, -2}};
        int k = 2;
        int[][] expected = new int[][]{{2}};

        int[][] actual = solution.minAbsDiff(grid, k);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[3,-1]], k = 1
        // Output: [[0,0]]
        int[][] grid = new int[][]{{3, -1}};
        int k = 1;
        int[][] expected = new int[][]{{0, 0}};

        int[][] actual = solution.minAbsDiff(grid, k);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  grid = [[1,-2,3],[2,3,5]], k = 2
        // Output: [[1,2]]
        int[][] grid = new int[][]{{1, -2, 3}, {2, 3, 5}};
        int k = 2;
        int[][] expected = new int[][]{{1, 2}};

        int[][] actual = solution.minAbsDiff(grid, k);

        assertArrayEquals(expected, actual);
    }
}
