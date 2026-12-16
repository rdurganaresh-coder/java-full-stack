package leetcode.graphs.lc_0882_reachable_nodes_in_subdivided_graph.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0882_ReachableNodesInSubdividedGraph_Approach2}.
 * Problem: Reachable Nodes In Subdivided Graph - https://leetcode.com/problems/reachable-nodes-in-subdivided-graph/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0882_ReachableNodesInSubdividedGraph_Approach2Test {

    private final Solution0882_ReachableNodesInSubdividedGraph_Approach2 solution = new Solution0882_ReachableNodesInSubdividedGraph_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  edges = [[0,1,10],[0,2,1],[1,2,2]], maxMoves = 6, n = 3
        // Output: 13
        int[][] edges = new int[][]{{0, 1, 10}, {0, 2, 1}, {1, 2, 2}};
        int maxMoves = 6;
        int n = 3;
        int expected = 13;

        int actual = solution.reachableNodes(edges, maxMoves, n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  edges = [[0,1,4],[1,2,6],[0,2,8],[1,3,1]], maxMoves = 10, n = 4
        // Output: 23
        int[][] edges = new int[][]{{0, 1, 4}, {1, 2, 6}, {0, 2, 8}, {1, 3, 1}};
        int maxMoves = 10;
        int n = 4;
        int expected = 23;

        int actual = solution.reachableNodes(edges, maxMoves, n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  edges = [[1,2,4],[1,4,5],[1,3,1],[2,3,4],[3,4,5]], maxMoves = 17, n = 5
        // Output: 1
        int[][] edges = new int[][]{{1, 2, 4}, {1, 4, 5}, {1, 3, 1}, {2, 3, 4}, {3, 4, 5}};
        int maxMoves = 17;
        int n = 5;
        int expected = 1;

        int actual = solution.reachableNodes(edges, maxMoves, n);

        assertEquals(expected, actual);
    }
}
