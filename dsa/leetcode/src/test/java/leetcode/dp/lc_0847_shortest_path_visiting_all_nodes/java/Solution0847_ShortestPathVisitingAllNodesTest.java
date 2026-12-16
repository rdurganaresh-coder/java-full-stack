package leetcode.dp.lc_0847_shortest_path_visiting_all_nodes.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0847_ShortestPathVisitingAllNodes}.
 * Problem: Shortest Path Visiting All Nodes - https://leetcode.com/problems/shortest-path-visiting-all-nodes/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0847_ShortestPathVisitingAllNodesTest {

    private final Solution0847_ShortestPathVisitingAllNodes solution = new Solution0847_ShortestPathVisitingAllNodes();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  graph = [[1,2,3],[0],[0],[0]]
        // Output: 4
        int[][] graph = new int[][]{{1, 2, 3}, {0}, {0}, {0}};
        int expected = 4;

        int actual = solution.shortestPathLength(graph);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  graph = [[1],[0,2,4],[1,3,4],[2],[1,2]]
        // Output: 4
        int[][] graph = new int[][]{{1}, {0, 2, 4}, {1, 3, 4}, {2}, {1, 2}};
        int expected = 4;

        int actual = solution.shortestPathLength(graph);

        assertEquals(expected, actual);
    }
}
