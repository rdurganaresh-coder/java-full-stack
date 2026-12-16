package leetcode.arrays.lc_0785_is_graph_bipartite.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0785_IsGraphBipartite_Approach1}.
 * Problem: Is Graph Bipartite? - https://leetcode.com/problems/is-graph-bipartite/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0785_IsGraphBipartite_Approach1Test {

    private final Solution0785_IsGraphBipartite_Approach1 solution = new Solution0785_IsGraphBipartite_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  graph = [[1,2,3],[0,2],[0,1,3],[0,2]]
        // Output: false
        int[][] graph = new int[][]{{1, 2, 3}, {0, 2}, {0, 1, 3}, {0, 2}};
        boolean expected = false;

        boolean actual = solution.isBipartite(graph);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  graph = [[1,3],[0,2],[1,3],[0,2]]
        // Output: true
        int[][] graph = new int[][]{{1, 3}, {0, 2}, {1, 3}, {0, 2}};
        boolean expected = true;

        boolean actual = solution.isBipartite(graph);

        assertEquals(expected, actual);
    }
}
