package leetcode.trees.lc_2368_reachable_nodes_with_restrictions.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2368_ReachableNodesWithRestrictions_Approach2}.
 * Problem: Reachable Nodes With Restrictions - https://leetcode.com/problems/reachable-nodes-with-restrictions/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2368_ReachableNodesWithRestrictions_Approach2Test {

    private final Solution2368_ReachableNodesWithRestrictions_Approach2 solution = new Solution2368_ReachableNodesWithRestrictions_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 7, edges = [[0,1],[1,2],[3,1],[4,0],[0,5],[5,6]], restricted = [4,5]
        // Output: 4
        int n = 7;
        int[][] edges = new int[][]{{0, 1}, {1, 2}, {3, 1}, {4, 0}, {0, 5}, {5, 6}};
        int[] restricted = new int[]{4, 5};
        int expected = 4;

        int actual = solution.reachableNodes(n, edges, restricted);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 7, edges = [[0,1],[0,2],[0,5],[0,4],[3,2],[6,5]], restricted = [4,2,1]
        // Output: 3
        int n = 7;
        int[][] edges = new int[][]{{0, 1}, {0, 2}, {0, 5}, {0, 4}, {3, 2}, {6, 5}};
        int[] restricted = new int[]{4, 2, 1};
        int expected = 3;

        int actual = solution.reachableNodes(n, edges, restricted);

        assertEquals(expected, actual);
    }
}
