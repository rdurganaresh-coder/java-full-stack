package leetcode.trees.lc_3367_maximize_sum_of_weights_after_edge_removals.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3367_MaximizeSumOfWeightsAfterEdgeRemovals_Approach2}.
 * Problem: Maximize Sum of Weights after Edge Removals - https://leetcode.com/problems/maximize-sum-of-weights-after-edge-removals/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3367_MaximizeSumOfWeightsAfterEdgeRemovals_Approach2Test {

    private final Solution3367_MaximizeSumOfWeightsAfterEdgeRemovals_Approach2 solution = new Solution3367_MaximizeSumOfWeightsAfterEdgeRemovals_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  edges = [[0,1,4],[0,2,2],[2,3,12],[2,4,6]], k = 2
        // Output: 22
        int[][] edges = new int[][]{{0, 1, 4}, {0, 2, 2}, {2, 3, 12}, {2, 4, 6}};
        int k = 2;
        long expected = 22L;

        long actual = solution.maximizeSumOfWeights(edges, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  edges = [[0,1,5],[1,2,10],[0,3,15],[3,4,20],[3,5,5],[0,6,10]], k = 3
        // Output: 65
        int[][] edges = new int[][]{{0, 1, 5}, {1, 2, 10}, {0, 3, 15}, {3, 4, 20}, {3, 5, 5}, {0, 6, 10}};
        int k = 3;
        long expected = 65L;

        long actual = solution.maximizeSumOfWeights(edges, k);

        assertEquals(expected, actual);
    }
}
