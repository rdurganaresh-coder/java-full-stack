package leetcode.trees.lc_3372_maximize_the_number_of_target_nodes_after_connecting_trees_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3372_MaximizeTheNumberOfTargetNodesAfterConnectingTreesI_Approach1}.
 * Problem: Maximize the Number of Target Nodes After Connecting Trees I - https://leetcode.com/problems/maximize-the-number-of-target-nodes-after-connecting-trees-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3372_MaximizeTheNumberOfTargetNodesAfterConnectingTreesI_Approach1Test {

    private final Solution3372_MaximizeTheNumberOfTargetNodesAfterConnectingTreesI_Approach1 solution = new Solution3372_MaximizeTheNumberOfTargetNodesAfterConnectingTreesI_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  edges1 = [[0,1],[0,2],[2,3],[2,4]], edges2 = [[0,1],[0,2],[0,3],[2,7],[1,4],[4,5],[4,6]], k = 2
        // Output: [9,7,9,8,8]
        int[][] edges1 = new int[][]{{0, 1}, {0, 2}, {2, 3}, {2, 4}};
        int[][] edges2 = new int[][]{{0, 1}, {0, 2}, {0, 3}, {2, 7}, {1, 4}, {4, 5}, {4, 6}};
        int k = 2;
        int[] expected = new int[]{9, 7, 9, 8, 8};

        int[] actual = solution.maxTargetNodes(edges1, edges2, k);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  edges1 = [[0,1],[0,2],[0,3],[0,4]], edges2 = [[0,1],[1,2],[2,3]], k = 1
        // Output: [6,3,3,3,3]
        int[][] edges1 = new int[][]{{0, 1}, {0, 2}, {0, 3}, {0, 4}};
        int[][] edges2 = new int[][]{{0, 1}, {1, 2}, {2, 3}};
        int k = 1;
        int[] expected = new int[]{6, 3, 3, 3, 3};

        int[] actual = solution.maxTargetNodes(edges1, edges2, k);

        assertArrayEquals(expected, actual);
    }
}
