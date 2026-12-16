package leetcode.graphs.lc_2203_minimum_weighted_subgraph_with_the_required_paths.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2203_MinimumWeightedSubgraphWithTheRequiredPaths_Approach3}.
 * Problem: Minimum Weighted Subgraph With the Required Paths - https://leetcode.com/problems/minimum-weighted-subgraph-with-the-required-paths/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2203_MinimumWeightedSubgraphWithTheRequiredPaths_Approach3Test {

    private final Solution2203_MinimumWeightedSubgraphWithTheRequiredPaths_Approach3 solution = new Solution2203_MinimumWeightedSubgraphWithTheRequiredPaths_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 6, edges = [[0,2,2],[0,5,6],[1,0,3],[1,4,5],[2,1,1],[2,3,3],[2,3,4],[3,4,2],[4,5,1]], src1 = 0, src2 = 1, dest = 5
        // Output: 9
        int n = 6;
        int[][] edges = new int[][]{{0, 2, 2}, {0, 5, 6}, {1, 0, 3}, {1, 4, 5}, {2, 1, 1}, {2, 3, 3}, {2, 3, 4}, {3, 4, 2}, {4, 5, 1}};
        int src1 = 0;
        int src2 = 1;
        int dest = 5;
        long expected = 9L;

        long actual = solution.minimumWeight(n, edges, src1, src2, dest);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3, edges = [[0,1,1],[2,1,1]], src1 = 0, src2 = 1, dest = 2
        // Output: -1
        int n = 3;
        int[][] edges = new int[][]{{0, 1, 1}, {2, 1, 1}};
        int src1 = 0;
        int src2 = 1;
        int dest = 2;
        long expected = -1L;

        long actual = solution.minimumWeight(n, edges, src1, src2, dest);

        assertEquals(expected, actual);
    }
}
