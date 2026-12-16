package leetcode.arrays.lc_2374_node_with_highest_edge_score.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2374_NodeWithHighestEdgeScore}.
 * Problem: Node With Highest Edge Score - https://leetcode.com/problems/node-with-highest-edge-score/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2374_NodeWithHighestEdgeScoreTest {

    private final Solution2374_NodeWithHighestEdgeScore solution = new Solution2374_NodeWithHighestEdgeScore();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  edges = [1,0,0,0,0,7,7,5]
        // Output: 7
        int[] edges = new int[]{1, 0, 0, 0, 0, 7, 7, 5};
        int expected = 7;

        int actual = solution.edgeScore(edges);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  edges = [2,0,0,2]
        // Output: 0
        int[] edges = new int[]{2, 0, 0, 2};
        int expected = 0;

        int actual = solution.edgeScore(edges);

        assertEquals(expected, actual);
    }
}
