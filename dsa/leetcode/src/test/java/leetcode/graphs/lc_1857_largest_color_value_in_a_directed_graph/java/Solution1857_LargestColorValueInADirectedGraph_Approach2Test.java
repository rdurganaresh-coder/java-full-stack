package leetcode.graphs.lc_1857_largest_color_value_in_a_directed_graph.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1857_LargestColorValueInADirectedGraph_Approach2}.
 * Problem: Largest Color Value in a Directed Graph - https://leetcode.com/problems/largest-color-value-in-a-directed-graph/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution1857_LargestColorValueInADirectedGraph_Approach2Test {

    private final Solution1857_LargestColorValueInADirectedGraph_Approach2 solution = new Solution1857_LargestColorValueInADirectedGraph_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  colors = "abaca", edges = [[0,1],[0,2],[2,3],[3,4]]
        // Output: 3
        String colors = "abaca";
        int[][] edges = new int[][]{{0, 1}, {0, 2}, {2, 3}, {3, 4}};
        int expected = 3;

        int actual = solution.largestPathValue(colors, edges);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  colors = "a", edges = [[0,0]]
        // Output: -1
        String colors = "a";
        int[][] edges = new int[][]{{0, 0}};
        int expected = -1;

        int actual = solution.largestPathValue(colors, edges);

        assertEquals(expected, actual);
    }
}
