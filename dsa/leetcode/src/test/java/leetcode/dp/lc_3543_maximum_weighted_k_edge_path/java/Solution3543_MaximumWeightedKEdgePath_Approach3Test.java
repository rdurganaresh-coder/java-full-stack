package leetcode.dp.lc_3543_maximum_weighted_k_edge_path.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3543_MaximumWeightedKEdgePath_Approach3}.
 * Problem: Maximum Weighted K-Edge Path - https://leetcode.com/problems/maximum-weighted-k-edge-path/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3543_MaximumWeightedKEdgePath_Approach3Test {

    private final Solution3543_MaximumWeightedKEdgePath_Approach3 solution = new Solution3543_MaximumWeightedKEdgePath_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3, edges = [[0,1,1],[1,2,2]], k = 2, t = 4
        // Output: 3
        int n = 3;
        int[][] edges = new int[][]{{0, 1, 1}, {1, 2, 2}};
        int k = 2;
        int t = 4;
        int expected = 3;

        int actual = solution.maxWeight(n, edges, k, t);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3, edges = [[0,1,2],[0,2,3]], k = 1, t = 3
        // Output: 2
        int n = 3;
        int[][] edges = new int[][]{{0, 1, 2}, {0, 2, 3}};
        int k = 1;
        int t = 3;
        int expected = 2;

        int actual = solution.maxWeight(n, edges, k, t);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 3, edges = [[0,1,6],[1,2,8]], k = 1, t = 6
        // Output: -1
        int n = 3;
        int[][] edges = new int[][]{{0, 1, 6}, {1, 2, 8}};
        int k = 1;
        int t = 6;
        int expected = -1;

        int actual = solution.maxWeight(n, edges, k, t);

        assertEquals(expected, actual);
    }
}
