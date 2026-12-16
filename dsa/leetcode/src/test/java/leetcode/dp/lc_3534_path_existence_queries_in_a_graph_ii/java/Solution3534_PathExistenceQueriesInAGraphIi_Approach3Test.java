package leetcode.dp.lc_3534_path_existence_queries_in_a_graph_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3534_PathExistenceQueriesInAGraphIi_Approach3}.
 * Problem: Path Existence Queries in a Graph II - https://leetcode.com/problems/path-existence-queries-in-a-graph-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3534_PathExistenceQueriesInAGraphIi_Approach3Test {

    private final Solution3534_PathExistenceQueriesInAGraphIi_Approach3 solution = new Solution3534_PathExistenceQueriesInAGraphIi_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 5, nums = [1,8,3,4,2], maxDiff = 3, queries = [[0,3],[2,4]]
        // Output: [1,1]
        int n = 5;
        int[] nums = new int[]{1, 8, 3, 4, 2};
        int maxDiff = 3;
        int[][] queries = new int[][]{{0, 3}, {2, 4}};
        int[] expected = new int[]{1, 1};

        int[] actual = solution.pathExistenceQueries(n, nums, maxDiff, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 5, nums = [5,3,1,9,10], maxDiff = 2, queries = [[0,1],[0,2],[2,3],[4,3]]
        // Output: [1,2,-1,1]
        int n = 5;
        int[] nums = new int[]{5, 3, 1, 9, 10};
        int maxDiff = 2;
        int[][] queries = new int[][]{{0, 1}, {0, 2}, {2, 3}, {4, 3}};
        int[] expected = new int[]{1, 2, -1, 1};

        int[] actual = solution.pathExistenceQueries(n, nums, maxDiff, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 3, nums = [3,6,1], maxDiff = 1, queries = [[0,0],[0,1],[1,2]]
        // Output: [0,-1,-1]
        int n = 3;
        int[] nums = new int[]{3, 6, 1};
        int maxDiff = 1;
        int[][] queries = new int[][]{{0, 0}, {0, 1}, {1, 2}};
        int[] expected = new int[]{0, -1, -1};

        int[] actual = solution.pathExistenceQueries(n, nums, maxDiff, queries);

        assertArrayEquals(expected, actual);
    }
}
