package leetcode.math_bits.lc_3108_minimum_cost_walk_in_weighted_graph.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3108_MinimumCostWalkInWeightedGraph_Approach3}.
 * Problem: Minimum Cost Walk in Weighted Graph - https://leetcode.com/problems/minimum-cost-walk-in-weighted-graph/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3108_MinimumCostWalkInWeightedGraph_Approach3Test {

    private final Solution3108_MinimumCostWalkInWeightedGraph_Approach3 solution = new Solution3108_MinimumCostWalkInWeightedGraph_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 5, edges = [[0,1,7],[1,3,7],[1,2,1]], query = [[0,3],[3,4]]
        // Output: [1,-1]
        int n = 5;
        int[][] edges = new int[][]{{0, 1, 7}, {1, 3, 7}, {1, 2, 1}};
        int[][] queries = new int[][]{{0, 3}, {3, 4}};
        int[] expected = new int[]{1, -1};

        int[] actual = solution.minimumCost(n, edges, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3, edges = [[0,2,7],[0,1,15],[1,2,6],[1,2,1]], query = [[1,2]]
        // Output: [0]
        int n = 3;
        int[][] edges = new int[][]{{0, 2, 7}, {0, 1, 15}, {1, 2, 6}, {1, 2, 1}};
        int[][] queries = new int[][]{{1, 2}};
        int[] expected = new int[]{0};

        int[] actual = solution.minimumCost(n, edges, queries);

        assertArrayEquals(expected, actual);
    }
}
