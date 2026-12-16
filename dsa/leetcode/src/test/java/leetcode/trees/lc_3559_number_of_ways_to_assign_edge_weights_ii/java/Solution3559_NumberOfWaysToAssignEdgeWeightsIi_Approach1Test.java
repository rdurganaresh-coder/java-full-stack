package leetcode.trees.lc_3559_number_of_ways_to_assign_edge_weights_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3559_NumberOfWaysToAssignEdgeWeightsIi_Approach1}.
 * Problem: Number of Ways to Assign Edge Weights II - https://leetcode.com/problems/number-of-ways-to-assign-edge-weights-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3559_NumberOfWaysToAssignEdgeWeightsIi_Approach1Test {

    private final Solution3559_NumberOfWaysToAssignEdgeWeightsIi_Approach1 solution = new Solution3559_NumberOfWaysToAssignEdgeWeightsIi_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  edges = [[1,2]], queries = [[1,1],[1,2]]
        // Output: [0,1]
        int[][] edges = new int[][]{{1, 2}};
        int[][] queries = new int[][]{{1, 1}, {1, 2}};
        int[] expected = new int[]{0, 1};

        int[] actual = solution.assignEdgeWeights(edges, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  edges = [[1,2],[1,3],[3,4],[3,5]], queries = [[1,4],[3,4],[2,5]]
        // Output: [2,1,4]
        int[][] edges = new int[][]{{1, 2}, {1, 3}, {3, 4}, {3, 5}};
        int[][] queries = new int[][]{{1, 4}, {3, 4}, {2, 5}};
        int[] expected = new int[]{2, 1, 4};

        int[] actual = solution.assignEdgeWeights(edges, queries);

        assertArrayEquals(expected, actual);
    }
}
