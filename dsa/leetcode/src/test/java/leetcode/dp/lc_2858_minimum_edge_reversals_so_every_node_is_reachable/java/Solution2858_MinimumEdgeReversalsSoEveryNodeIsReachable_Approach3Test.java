package leetcode.dp.lc_2858_minimum_edge_reversals_so_every_node_is_reachable.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2858_MinimumEdgeReversalsSoEveryNodeIsReachable_Approach3}.
 * Problem: Minimum Edge Reversals So Every Node Is Reachable - https://leetcode.com/problems/minimum-edge-reversals-so-every-node-is-reachable/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2858_MinimumEdgeReversalsSoEveryNodeIsReachable_Approach3Test {

    private final Solution2858_MinimumEdgeReversalsSoEveryNodeIsReachable_Approach3 solution = new Solution2858_MinimumEdgeReversalsSoEveryNodeIsReachable_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 4, edges = [[2,0],[2,1],[1,3]]
        // Output: [1,1,0,2]
        int n = 4;
        int[][] edges = new int[][]{{2, 0}, {2, 1}, {1, 3}};
        int[] expected = new int[]{1, 1, 0, 2};

        int[] actual = solution.minEdgeReversals(n, edges);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3, edges = [[1,2],[2,0]]
        // Output: [2,0,1]
        int n = 3;
        int[][] edges = new int[][]{{1, 2}, {2, 0}};
        int[] expected = new int[]{2, 0, 1};

        int[] actual = solution.minEdgeReversals(n, edges);

        assertArrayEquals(expected, actual);
    }
}
