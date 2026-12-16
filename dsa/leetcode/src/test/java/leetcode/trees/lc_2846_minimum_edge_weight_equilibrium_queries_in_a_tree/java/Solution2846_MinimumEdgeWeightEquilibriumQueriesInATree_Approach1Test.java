package leetcode.trees.lc_2846_minimum_edge_weight_equilibrium_queries_in_a_tree.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2846_MinimumEdgeWeightEquilibriumQueriesInATree_Approach1}.
 * Problem: Minimum Edge Weight Equilibrium Queries in a Tree - https://leetcode.com/problems/minimum-edge-weight-equilibrium-queries-in-a-tree/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2846_MinimumEdgeWeightEquilibriumQueriesInATree_Approach1Test {

    private final Solution2846_MinimumEdgeWeightEquilibriumQueriesInATree_Approach1 solution = new Solution2846_MinimumEdgeWeightEquilibriumQueriesInATree_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 7, edges = [[0,1,1],[1,2,1],[2,3,1],[3,4,2],[4,5,2],[5,6,2]], queries = [[0,3],[3,6],[2,6],[0,6]]
        // Output: [0,0,1,3]
        int n = 7;
        int[][] edges = new int[][]{{0, 1, 1}, {1, 2, 1}, {2, 3, 1}, {3, 4, 2}, {4, 5, 2}, {5, 6, 2}};
        int[][] queries = new int[][]{{0, 3}, {3, 6}, {2, 6}, {0, 6}};
        int[] expected = new int[]{0, 0, 1, 3};

        int[] actual = solution.minOperationsQueries(n, edges, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 8, edges = [[1,2,6],[1,3,4],[2,4,6],[2,5,3],[3,6,6],[3,0,8],[7,0,2]], queries = [[4,6],[0,4],[6,5],[7,4]]
        // Output: [1,2,2,3]
        int n = 8;
        int[][] edges = new int[][]{{1, 2, 6}, {1, 3, 4}, {2, 4, 6}, {2, 5, 3}, {3, 6, 6}, {3, 0, 8}, {7, 0, 2}};
        int[][] queries = new int[][]{{4, 6}, {0, 4}, {6, 5}, {7, 4}};
        int[] expected = new int[]{1, 2, 2, 3};

        int[] actual = solution.minOperationsQueries(n, edges, queries);

        assertArrayEquals(expected, actual);
    }
}
