package leetcode.graphs.lc_2192_all_ancestors_of_a_node_in_a_directed_acyclic_graph.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2192_AllAncestorsOfANodeInADirectedAcyclicGraph_Approach3}.
 * Problem: All Ancestors of a Node in a Directed Acyclic Graph - https://leetcode.com/problems/all-ancestors-of-a-node-in-a-directed-acyclic-graph/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2192_AllAncestorsOfANodeInADirectedAcyclicGraph_Approach3Test {

    private final Solution2192_AllAncestorsOfANodeInADirectedAcyclicGraph_Approach3 solution = new Solution2192_AllAncestorsOfANodeInADirectedAcyclicGraph_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 8, edgeList = [[0,3],[0,4],[1,3],[2,4],[2,7],[3,5],[3,6],[3,7],[4,6]]
        // Output: [[],[],[],[0,1],[0,2],[0,1,3],[0,1,2,3,4],[0,1,2,3]]
        int n = 8;
        int[][] edges = new int[][]{{0, 3}, {0, 4}, {1, 3}, {2, 4}, {2, 7}, {3, 5}, {3, 6}, {3, 7}, {4, 6}};
        List<List<Integer>> expected = List.of(List.of(), List.of(), List.of(), List.of(0, 1), List.of(0, 2), List.of(0, 1, 3), List.of(0, 1, 2, 3, 4), List.of(0, 1, 2, 3));

        List<List<Integer>> actual = solution.getAncestors(n, edges);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 5, edgeList = [[0,1],[0,2],[0,3],[0,4],[1,2],[1,3],[1,4],[2,3],[2,4],[3,4]]
        // Output: [[],[0],[0,1],[0,1,2],[0,1,2,3]]
        int n = 5;
        int[][] edges = new int[][]{{0, 1}, {0, 2}, {0, 3}, {0, 4}, {1, 2}, {1, 3}, {1, 4}, {2, 3}, {2, 4}, {3, 4}};
        List<List<Integer>> expected = List.of(List.of(), List.of(0), List.of(0, 1), List.of(0, 1, 2), List.of(0, 1, 2, 3));

        List<List<Integer>> actual = solution.getAncestors(n, edges);

        assertEquals(expected, actual);
    }
}
