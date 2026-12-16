package leetcode.arrays.lc_2608_shortest_cycle_in_a_graph.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2608_ShortestCycleInAGraph_Approach1}.
 * Problem: Shortest Cycle in a Graph - https://leetcode.com/problems/shortest-cycle-in-a-graph/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2608_ShortestCycleInAGraph_Approach1Test {

    private final Solution2608_ShortestCycleInAGraph_Approach1 solution = new Solution2608_ShortestCycleInAGraph_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 7, edges = [[0,1],[1,2],[2,0],[3,4],[4,5],[5,6],[6,3]]
        // Output: 3
        int n = 7;
        int[][] edges = new int[][]{{0, 1}, {1, 2}, {2, 0}, {3, 4}, {4, 5}, {5, 6}, {6, 3}};
        int expected = 3;

        int actual = solution.findShortestCycle(n, edges);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 4, edges = [[0,1],[0,2]]
        // Output: -1
        int n = 4;
        int[][] edges = new int[][]{{0, 1}, {0, 2}};
        int expected = -1;

        int actual = solution.findShortestCycle(n, edges);

        assertEquals(expected, actual);
    }
}
