package leetcode.arrays.lc_2493_divide_nodes_into_the_maximum_number_of_groups.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2493_DivideNodesIntoTheMaximumNumberOfGroups_Approach1}.
 * Problem: Divide Nodes Into the Maximum Number of Groups - https://leetcode.com/problems/divide-nodes-into-the-maximum-number-of-groups/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2493_DivideNodesIntoTheMaximumNumberOfGroups_Approach1Test {

    private final Solution2493_DivideNodesIntoTheMaximumNumberOfGroups_Approach1 solution = new Solution2493_DivideNodesIntoTheMaximumNumberOfGroups_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 6, edges = [[1,2],[1,4],[1,5],[2,6],[2,3],[4,6]]
        // Output: 4
        int n = 6;
        int[][] edges = new int[][]{{1, 2}, {1, 4}, {1, 5}, {2, 6}, {2, 3}, {4, 6}};
        int expected = 4;

        int actual = solution.magnificentSets(n, edges);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3, edges = [[1,2],[2,3],[3,1]]
        // Output: -1
        int n = 3;
        int[][] edges = new int[][]{{1, 2}, {2, 3}, {3, 1}};
        int expected = -1;

        int actual = solution.magnificentSets(n, edges);

        assertEquals(expected, actual);
    }
}
