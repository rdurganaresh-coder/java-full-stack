package leetcode.arrays.lc_2359_find_closest_node_to_given_two_nodes.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2359_FindClosestNodeToGivenTwoNodes_Approach3}.
 * Problem: Find Closest Node to Given Two Nodes - https://leetcode.com/problems/find-closest-node-to-given-two-nodes/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution2359_FindClosestNodeToGivenTwoNodes_Approach3Test {

    private final Solution2359_FindClosestNodeToGivenTwoNodes_Approach3 solution = new Solution2359_FindClosestNodeToGivenTwoNodes_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  edges = [2,2,3,-1], node1 = 0, node2 = 1
        // Output: 2
        int[] edges = new int[]{2, 2, 3, -1};
        int start1 = 0;
        int start2 = 1;
        int expected = 2;

        int actual = solution.closestMeetingNode(edges, start1, start2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  edges = [1,2,-1], node1 = 0, node2 = 2
        // Output: 2
        int[] edges = new int[]{1, 2, -1};
        int start1 = 0;
        int start2 = 2;
        int expected = 2;

        int actual = solution.closestMeetingNode(edges, start1, start2);

        assertEquals(expected, actual);
    }
}
