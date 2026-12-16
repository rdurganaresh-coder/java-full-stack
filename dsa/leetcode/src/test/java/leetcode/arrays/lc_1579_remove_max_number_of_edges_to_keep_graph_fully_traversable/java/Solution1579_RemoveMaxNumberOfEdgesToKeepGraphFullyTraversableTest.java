package leetcode.arrays.lc_1579_remove_max_number_of_edges_to_keep_graph_fully_traversable.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1579_RemoveMaxNumberOfEdgesToKeepGraphFullyTraversable}.
 * Problem: Remove Max Number of Edges to Keep Graph Fully Traversable - https://leetcode.com/problems/remove-max-number-of-edges-to-keep-graph-fully-traversable/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1579_RemoveMaxNumberOfEdgesToKeepGraphFullyTraversableTest {

    private final Solution1579_RemoveMaxNumberOfEdgesToKeepGraphFullyTraversable solution = new Solution1579_RemoveMaxNumberOfEdgesToKeepGraphFullyTraversable();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 4, edges = [[3,1,2],[3,2,3],[1,1,3],[1,2,4],[1,1,2],[2,3,4]]
        // Output: 2
        int n = 4;
        int[][] edges = new int[][]{{3, 1, 2}, {3, 2, 3}, {1, 1, 3}, {1, 2, 4}, {1, 1, 2}, {2, 3, 4}};
        int expected = 2;

        int actual = solution.maxNumEdgesToRemove(n, edges);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 4, edges = [[3,1,2],[3,2,3],[1,1,4],[2,1,4]]
        // Output: 0
        int n = 4;
        int[][] edges = new int[][]{{3, 1, 2}, {3, 2, 3}, {1, 1, 4}, {2, 1, 4}};
        int expected = 0;

        int actual = solution.maxNumEdgesToRemove(n, edges);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 4, edges = [[3,2,3],[1,1,2],[2,3,4]]
        // Output: -1
        int n = 4;
        int[][] edges = new int[][]{{3, 2, 3}, {1, 1, 2}, {2, 3, 4}};
        int expected = -1;

        int actual = solution.maxNumEdgesToRemove(n, edges);

        assertEquals(expected, actual);
    }
}
