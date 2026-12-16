package leetcode.graphs.lc_2876_count_visited_nodes_in_a_directed_graph.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2876_CountVisitedNodesInADirectedGraph}.
 * Problem: Count Visited Nodes in a Directed Graph - https://leetcode.com/problems/count-visited-nodes-in-a-directed-graph/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2876_CountVisitedNodesInADirectedGraphTest {

    private final Solution2876_CountVisitedNodesInADirectedGraph solution = new Solution2876_CountVisitedNodesInADirectedGraph();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  edges = [1,2,0,0]
        // Output: [3,3,3,4]
        List<Integer> edges = new ArrayList<>(List.of(1, 2, 0, 0));
        int[] expected = new int[]{3, 3, 3, 4};

        int[] actual = solution.countVisitedNodes(edges);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  edges = [1,2,3,4,0]
        // Output: [5,5,5,5,5]
        List<Integer> edges = new ArrayList<>(List.of(1, 2, 3, 4, 0));
        int[] expected = new int[]{5, 5, 5, 5, 5};

        int[] actual = solution.countVisitedNodes(edges);

        assertArrayEquals(expected, actual);
    }
}
