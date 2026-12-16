package leetcode.trees.lc_3373_maximize_the_number_of_target_nodes_after_connecting_trees_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3373_MaximizeTheNumberOfTargetNodesAfterConnectingTreesIi_Approach1}.
 * Problem: Maximize the Number of Target Nodes After Connecting Trees II - https://leetcode.com/problems/maximize-the-number-of-target-nodes-after-connecting-trees-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3373_MaximizeTheNumberOfTargetNodesAfterConnectingTreesIi_Approach1Test {

    private final Solution3373_MaximizeTheNumberOfTargetNodesAfterConnectingTreesIi_Approach1 solution = new Solution3373_MaximizeTheNumberOfTargetNodesAfterConnectingTreesIi_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  edges1 = [[0,1],[0,2],[2,3],[2,4]], edges2 = [[0,1],[0,2],[0,3],[2,7],[1,4],[4,5],[4,6]]
        // Output: [8,7,7,8,8]
        int[][] edges1 = new int[][]{{0, 1}, {0, 2}, {2, 3}, {2, 4}};
        int[][] edges2 = new int[][]{{0, 1}, {0, 2}, {0, 3}, {2, 7}, {1, 4}, {4, 5}, {4, 6}};
        int[] expected = new int[]{8, 7, 7, 8, 8};

        int[] actual = solution.maxTargetNodes(edges1, edges2);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  edges1 = [[0,1],[0,2],[0,3],[0,4]], edges2 = [[0,1],[1,2],[2,3]]
        // Output: [3,6,6,6,6]
        int[][] edges1 = new int[][]{{0, 1}, {0, 2}, {0, 3}, {0, 4}};
        int[][] edges2 = new int[][]{{0, 1}, {1, 2}, {2, 3}};
        int[] expected = new int[]{3, 6, 6, 6, 6};

        int[] actual = solution.maxTargetNodes(edges1, edges2);

        assertArrayEquals(expected, actual);
    }
}
