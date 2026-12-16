package leetcode.graphs.lc_3419_minimize_the_maximum_edge_weight_of_graph.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3419_MinimizeTheMaximumEdgeWeightOfGraph_Approach3}.
 * Problem: Minimize the Maximum Edge Weight of Graph - https://leetcode.com/problems/minimize-the-maximum-edge-weight-of-graph/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3419_MinimizeTheMaximumEdgeWeightOfGraph_Approach3Test {

    private final Solution3419_MinimizeTheMaximumEdgeWeightOfGraph_Approach3 solution = new Solution3419_MinimizeTheMaximumEdgeWeightOfGraph_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 5, edges = [[1,0,1],[2,0,2],[3,0,1],[4,3,1],[2,1,1]], threshold = 2
        // Output: 1
        int n = 5;
        int[][] edges = new int[][]{{1, 0, 1}, {2, 0, 2}, {3, 0, 1}, {4, 3, 1}, {2, 1, 1}};
        int threshold = 2;
        int expected = 1;

        int actual = solution.minMaxWeight(n, edges, threshold);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 5, edges = [[0,1,1],[0,2,2],[0,3,1],[0,4,1],[1,2,1],[1,4,1]], threshold = 1
        // Output: -1
        int n = 5;
        int[][] edges = new int[][]{{0, 1, 1}, {0, 2, 2}, {0, 3, 1}, {0, 4, 1}, {1, 2, 1}, {1, 4, 1}};
        int threshold = 1;
        int expected = -1;

        int actual = solution.minMaxWeight(n, edges, threshold);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 5, edges = [[1,2,1],[1,3,3],[1,4,5],[2,3,2],[3,4,2],[4,0,1]], threshold = 1
        // Output: 2
        int n = 5;
        int[][] edges = new int[][]{{1, 2, 1}, {1, 3, 3}, {1, 4, 5}, {2, 3, 2}, {3, 4, 2}, {4, 0, 1}};
        int threshold = 1;
        int expected = 2;

        int actual = solution.minMaxWeight(n, edges, threshold);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 4")
    void example4() {
        // Input:  n = 5, edges = [[1,2,1],[1,3,3],[1,4,5],[2,3,2],[4,0,1]], threshold = 1
        // Output: -1
        int n = 5;
        int[][] edges = new int[][]{{1, 2, 1}, {1, 3, 3}, {1, 4, 5}, {2, 3, 2}, {4, 0, 1}};
        int threshold = 1;
        int expected = -1;

        int actual = solution.minMaxWeight(n, edges, threshold);

        assertEquals(expected, actual);
    }
}
