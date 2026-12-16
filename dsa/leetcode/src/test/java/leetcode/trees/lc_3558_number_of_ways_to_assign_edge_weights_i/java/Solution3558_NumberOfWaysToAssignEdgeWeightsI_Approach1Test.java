package leetcode.trees.lc_3558_number_of_ways_to_assign_edge_weights_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3558_NumberOfWaysToAssignEdgeWeightsI_Approach1}.
 * Problem: Number of Ways to Assign Edge Weights I - https://leetcode.com/problems/number-of-ways-to-assign-edge-weights-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3558_NumberOfWaysToAssignEdgeWeightsI_Approach1Test {

    private final Solution3558_NumberOfWaysToAssignEdgeWeightsI_Approach1 solution = new Solution3558_NumberOfWaysToAssignEdgeWeightsI_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  edges = [[1,2]]
        // Output: 1
        int[][] edges = new int[][]{{1, 2}};
        int expected = 1;

        int actual = solution.assignEdgeWeights(edges);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  edges = [[1,2],[1,3],[3,4],[3,5]]
        // Output: 2
        int[][] edges = new int[][]{{1, 2}, {1, 3}, {3, 4}, {3, 5}};
        int expected = 2;

        int actual = solution.assignEdgeWeights(edges);

        assertEquals(expected, actual);
    }
}
