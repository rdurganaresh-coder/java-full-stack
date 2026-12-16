package leetcode.heaps.lc_2503_maximum_number_of_points_from_grid_queries.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2503_MaximumNumberOfPointsFromGridQueries_Approach3}.
 * Problem: Maximum Number of Points From Grid Queries - https://leetcode.com/problems/maximum-number-of-points-from-grid-queries/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2503_MaximumNumberOfPointsFromGridQueries_Approach3Test {

    private final Solution2503_MaximumNumberOfPointsFromGridQueries_Approach3 solution = new Solution2503_MaximumNumberOfPointsFromGridQueries_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[1,2,3],[2,5,7],[3,5,1]], queries = [5,6,2]
        // Output: [5,8,1]
        int[][] grid = new int[][]{{1, 2, 3}, {2, 5, 7}, {3, 5, 1}};
        int[] queries = new int[]{5, 6, 2};
        int[] expected = new int[]{5, 8, 1};

        int[] actual = solution.maxPoints(grid, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[5,2,1],[1,1,2]], queries = [3]
        // Output: [0]
        int[][] grid = new int[][]{{5, 2, 1}, {1, 1, 2}};
        int[] queries = new int[]{3};
        int[] expected = new int[]{0};

        int[] actual = solution.maxPoints(grid, queries);

        assertArrayEquals(expected, actual);
    }
}
