package leetcode.arrays.lc_1761_minimum_degree_of_a_connected_trio_in_a_graph.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1761_MinimumDegreeOfAConnectedTrioInAGraph}.
 * Problem: Minimum Degree of a Connected Trio in a Graph - https://leetcode.com/problems/minimum-degree-of-a-connected-trio-in-a-graph/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1761_MinimumDegreeOfAConnectedTrioInAGraphTest {

    private final Solution1761_MinimumDegreeOfAConnectedTrioInAGraph solution = new Solution1761_MinimumDegreeOfAConnectedTrioInAGraph();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 6, edges = [[1,2],[1,3],[3,2],[4,1],[5,2],[3,6]]
        // Output: 3
        int n = 6;
        int[][] edges = new int[][]{{1, 2}, {1, 3}, {3, 2}, {4, 1}, {5, 2}, {3, 6}};
        int expected = 3;

        int actual = solution.minTrioDegree(n, edges);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 7, edges = [[1,3],[4,1],[4,3],[2,5],[5,6],[6,7],[7,5],[2,6]]
        // Output: 0
        int n = 7;
        int[][] edges = new int[][]{{1, 3}, {4, 1}, {4, 3}, {2, 5}, {5, 6}, {6, 7}, {7, 5}, {2, 6}};
        int expected = 0;

        int actual = solution.minTrioDegree(n, edges);

        assertEquals(expected, actual);
    }
}
