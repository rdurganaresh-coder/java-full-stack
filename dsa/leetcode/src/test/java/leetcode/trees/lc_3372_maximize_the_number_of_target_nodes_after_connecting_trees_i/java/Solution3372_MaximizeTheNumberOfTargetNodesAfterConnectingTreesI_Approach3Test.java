package leetcode.trees.lc_3372_maximize_the_number_of_target_nodes_after_connecting_trees_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3372_MaximizeTheNumberOfTargetNodesAfterConnectingTreesI_Approach3}.
 * Problem: Maximize the Number of Target Nodes After Connecting Trees I - https://leetcode.com/problems/maximize-the-number-of-target-nodes-after-connecting-trees-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3372_MaximizeTheNumberOfTargetNodesAfterConnectingTreesI_Approach3Test {

    private final Solution3372_MaximizeTheNumberOfTargetNodesAfterConnectingTreesI_Approach3 solution = new Solution3372_MaximizeTheNumberOfTargetNodesAfterConnectingTreesI_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  edges1 = [[0,1],[0,2],[2,3],[2,4]], edges2 = [[0,1],[0,2],[0,3],[2,7],[1,4],[4,5],[4,6]], k = 2
        // Output: [9,7,9,8,8]
        List<List<Integer>> edges1 = new ArrayList<>(List.of(List.of(0, 1), List.of(0, 2), List.of(2, 3), List.of(2, 4)));
        List<List<Integer>> edges2 = new ArrayList<>(List.of(List.of(0, 1), List.of(0, 2), List.of(0, 3), List.of(2, 7), List.of(1, 4), List.of(4, 5), List.of(4, 6)));
        int k = 2;
        List<Integer> expected = List.of(9, 7, 9, 8, 8);

        List<Integer> actual = solution.maxTargetNodes(edges1, edges2, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  edges1 = [[0,1],[0,2],[0,3],[0,4]], edges2 = [[0,1],[1,2],[2,3]], k = 1
        // Output: [6,3,3,3,3]
        List<List<Integer>> edges1 = new ArrayList<>(List.of(List.of(0, 1), List.of(0, 2), List.of(0, 3), List.of(0, 4)));
        List<List<Integer>> edges2 = new ArrayList<>(List.of(List.of(0, 1), List.of(1, 2), List.of(2, 3)));
        int k = 1;
        List<Integer> expected = List.of(6, 3, 3, 3, 3);

        List<Integer> actual = solution.maxTargetNodes(edges1, edges2, k);

        assertEquals(expected, actual);
    }
}
