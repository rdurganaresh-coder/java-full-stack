package leetcode.binary_search.lc_3532_path_existence_queries_in_a_graph_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3532_PathExistenceQueriesInAGraphI_Approach1}.
 * Problem: Path Existence Queries in a Graph I - https://leetcode.com/problems/path-existence-queries-in-a-graph-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3532_PathExistenceQueriesInAGraphI_Approach1Test {

    private final Solution3532_PathExistenceQueriesInAGraphI_Approach1 solution = new Solution3532_PathExistenceQueriesInAGraphI_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 2, nums = [1,3], maxDiff = 1, queries = [[0,0],[0,1]]
        // Output: [true,false]
        int n = 2;
        int[] nums = new int[]{1, 3};
        int maxDiff = 1;
        int[][] queries = new int[][]{{0, 0}, {0, 1}};
        boolean[] expected = new boolean[]{true, false};

        boolean[] actual = solution.pathExistenceQueries(n, nums, maxDiff, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 4, nums = [2,5,6,8], maxDiff = 2, queries = [[0,1],[0,2],[1,3],[2,3]]
        // Output: [false,false,true,true]
        int n = 4;
        int[] nums = new int[]{2, 5, 6, 8};
        int maxDiff = 2;
        int[][] queries = new int[][]{{0, 1}, {0, 2}, {1, 3}, {2, 3}};
        boolean[] expected = new boolean[]{false, false, true, true};

        boolean[] actual = solution.pathExistenceQueries(n, nums, maxDiff, queries);

        assertArrayEquals(expected, actual);
    }
}
