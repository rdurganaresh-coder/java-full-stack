package leetcode.arrays.lc_3243_shortest_distance_after_road_addition_queries_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3243_ShortestDistanceAfterRoadAdditionQueriesI_Approach1}.
 * Problem: Shortest Distance After Road Addition Queries I - https://leetcode.com/problems/shortest-distance-after-road-addition-queries-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3243_ShortestDistanceAfterRoadAdditionQueriesI_Approach1Test {

    private final Solution3243_ShortestDistanceAfterRoadAdditionQueriesI_Approach1 solution = new Solution3243_ShortestDistanceAfterRoadAdditionQueriesI_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 5, queries = [[2,4],[0,2],[0,4]]
        // Output: [3,2,1]
        int n = 5;
        int[][] queries = new int[][]{{2, 4}, {0, 2}, {0, 4}};
        int[] expected = new int[]{3, 2, 1};

        int[] actual = solution.shortestDistanceAfterQueries(n, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 4, queries = [[0,3],[0,2]]
        // Output: [1,1]
        int n = 4;
        int[][] queries = new int[][]{{0, 3}, {0, 2}};
        int[] expected = new int[]{1, 1};

        int[] actual = solution.shortestDistanceAfterQueries(n, queries);

        assertArrayEquals(expected, actual);
    }
}
