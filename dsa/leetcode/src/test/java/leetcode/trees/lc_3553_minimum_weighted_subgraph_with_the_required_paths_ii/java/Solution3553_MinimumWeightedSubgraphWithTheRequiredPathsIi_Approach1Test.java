package leetcode.trees.lc_3553_minimum_weighted_subgraph_with_the_required_paths_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach1}.
 * Problem: Minimum Weighted Subgraph With the Required Paths II - https://leetcode.com/problems/minimum-weighted-subgraph-with-the-required-paths-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach1Test {

    private final Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach1 solution = new Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  edges = [[0,1,2],[1,2,3],[1,3,5],[1,4,4],[2,5,6]], queries = [[2,3,4],[0,2,5]]
        // Output: [12,11]
        int[][] edges = new int[][]{{0, 1, 2}, {1, 2, 3}, {1, 3, 5}, {1, 4, 4}, {2, 5, 6}};
        int[][] queries = new int[][]{{2, 3, 4}, {0, 2, 5}};
        int[] expected = new int[]{12, 11};

        int[] actual = solution.minimumWeight(edges, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  edges = [[1,0,8],[0,2,7]], queries = [[0,1,2]]
        // Output: [15]
        int[][] edges = new int[][]{{1, 0, 8}, {0, 2, 7}};
        int[][] queries = new int[][]{{0, 1, 2}};
        int[] expected = new int[]{15};

        int[] actual = solution.minimumWeight(edges, queries);

        assertArrayEquals(expected, actual);
    }
}
