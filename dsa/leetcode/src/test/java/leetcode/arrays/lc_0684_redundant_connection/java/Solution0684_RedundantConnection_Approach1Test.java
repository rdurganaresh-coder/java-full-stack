package leetcode.arrays.lc_0684_redundant_connection.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0684_RedundantConnection_Approach1}.
 * Problem: Redundant Connection - https://leetcode.com/problems/redundant-connection/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution0684_RedundantConnection_Approach1Test {

    private final Solution0684_RedundantConnection_Approach1 solution = new Solution0684_RedundantConnection_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  edges = [[1,2],[1,3],[2,3]]
        // Output: [2,3]
        int[][] edges = new int[][]{{1, 2}, {1, 3}, {2, 3}};
        int[] expected = new int[]{2, 3};

        int[] actual = solution.findRedundantConnection(edges);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  edges = [[1,2],[2,3],[3,4],[1,4],[1,5]]
        // Output: [1,4]
        int[][] edges = new int[][]{{1, 2}, {2, 3}, {3, 4}, {1, 4}, {1, 5}};
        int[] expected = new int[]{1, 4};

        int[] actual = solution.findRedundantConnection(edges);

        assertArrayEquals(expected, actual);
    }
}
