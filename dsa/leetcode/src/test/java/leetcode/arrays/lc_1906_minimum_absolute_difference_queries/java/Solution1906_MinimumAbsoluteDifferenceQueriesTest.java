package leetcode.arrays.lc_1906_minimum_absolute_difference_queries.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1906_MinimumAbsoluteDifferenceQueries}.
 * Problem: Minimum Absolute Difference Queries - https://leetcode.com/problems/minimum-absolute-difference-queries/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1906_MinimumAbsoluteDifferenceQueriesTest {

    private final Solution1906_MinimumAbsoluteDifferenceQueries solution = new Solution1906_MinimumAbsoluteDifferenceQueries();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,3,4,8], queries = [[0,1],[1,2],[2,3],[0,3]]
        // Output: [2,1,4,1]
        int[] nums = new int[]{1, 3, 4, 8};
        int[][] queries = new int[][]{{0, 1}, {1, 2}, {2, 3}, {0, 3}};
        int[] expected = new int[]{2, 1, 4, 1};

        int[] actual = solution.minDifference(nums, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [4,5,2,2,7,10], queries = [[2,3],[0,2],[0,5],[3,5]]
        // Output: [-1,1,1,3]
        int[] nums = new int[]{4, 5, 2, 2, 7, 10};
        int[][] queries = new int[][]{{2, 3}, {0, 2}, {0, 5}, {3, 5}};
        int[] expected = new int[]{-1, 1, 1, 3};

        int[] actual = solution.minDifference(nums, queries);

        assertArrayEquals(expected, actual);
    }
}
