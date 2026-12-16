package leetcode.arrays.lc_2316_count_unreachable_pairs_of_nodes_in_an_undirected_graph.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2316_CountUnreachablePairsOfNodesInAnUndirectedGraph}.
 * Problem: Count Unreachable Pairs of Nodes in an Undirected Graph - https://leetcode.com/problems/count-unreachable-pairs-of-nodes-in-an-undirected-graph/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2316_CountUnreachablePairsOfNodesInAnUndirectedGraphTest {

    private final Solution2316_CountUnreachablePairsOfNodesInAnUndirectedGraph solution = new Solution2316_CountUnreachablePairsOfNodesInAnUndirectedGraph();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3, edges = [[0,1],[0,2],[1,2]]
        // Output: 0
        int n = 3;
        int[][] edges = new int[][]{{0, 1}, {0, 2}, {1, 2}};
        long expected = 0L;

        long actual = solution.countPairs(n, edges);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 7, edges = [[0,2],[0,5],[2,4],[1,6],[5,4]]
        // Output: 14
        int n = 7;
        int[][] edges = new int[][]{{0, 2}, {0, 5}, {2, 4}, {1, 6}, {5, 4}};
        long expected = 14L;

        long actual = solution.countPairs(n, edges);

        assertEquals(expected, actual);
    }
}
