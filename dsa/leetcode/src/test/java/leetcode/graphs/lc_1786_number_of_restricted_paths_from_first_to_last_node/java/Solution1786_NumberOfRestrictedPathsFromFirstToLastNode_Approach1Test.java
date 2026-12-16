package leetcode.graphs.lc_1786_number_of_restricted_paths_from_first_to_last_node.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1786_NumberOfRestrictedPathsFromFirstToLastNode_Approach1}.
 * Problem: Number of Restricted Paths From First to Last Node - https://leetcode.com/problems/number-of-restricted-paths-from-first-to-last-node/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1786_NumberOfRestrictedPathsFromFirstToLastNode_Approach1Test {

    private final Solution1786_NumberOfRestrictedPathsFromFirstToLastNode_Approach1 solution = new Solution1786_NumberOfRestrictedPathsFromFirstToLastNode_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 5, edges = [[1,2,3],[1,3,3],[2,3,1],[1,4,2],[5,2,2],[3,5,1],[5,4,10]]
        // Output: 3
        int n = 5;
        int[][] edges = new int[][]{{1, 2, 3}, {1, 3, 3}, {2, 3, 1}, {1, 4, 2}, {5, 2, 2}, {3, 5, 1}, {5, 4, 10}};
        int expected = 3;

        int actual = solution.countRestrictedPaths(n, edges);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 7, edges = [[1,3,1],[4,1,2],[7,3,4],[2,5,3],[5,6,1],[6,7,2],[7,5,3],[2,6,4]]
        // Output: 1
        int n = 7;
        int[][] edges = new int[][]{{1, 3, 1}, {4, 1, 2}, {7, 3, 4}, {2, 5, 3}, {5, 6, 1}, {6, 7, 2}, {7, 5, 3}, {2, 6, 4}};
        int expected = 1;

        int actual = solution.countRestrictedPaths(n, edges);

        assertEquals(expected, actual);
    }
}
