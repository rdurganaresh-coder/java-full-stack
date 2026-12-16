package leetcode.math_bits.lc_3547_maximum_sum_of_edge_values_in_a_graph.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3547_MaximumSumOfEdgeValuesInAGraph_Approach2}.
 * Problem: Maximum Sum of Edge Values in a Graph - https://leetcode.com/problems/maximum-sum-of-edge-values-in-a-graph/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3547_MaximumSumOfEdgeValuesInAGraph_Approach2Test {

    private final Solution3547_MaximumSumOfEdgeValuesInAGraph_Approach2 solution = new Solution3547_MaximumSumOfEdgeValuesInAGraph_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 4, edges = [[0,1],[1,2],[2,3]]
        // Output: 23
        int n = 4;
        int[][] edges = new int[][]{{0, 1}, {1, 2}, {2, 3}};
        long expected = 23L;

        long actual = solution.maxScore(n, edges);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 6, edges = [[0,3],[4,5],[2,0],[1,3],[2,4],[1,5]]
        // Output: 82
        int n = 6;
        int[][] edges = new int[][]{{0, 3}, {4, 5}, {2, 0}, {1, 3}, {2, 4}, {1, 5}};
        long expected = 82L;

        long actual = solution.maxScore(n, edges);

        assertEquals(expected, actual);
    }
}
