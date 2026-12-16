package leetcode.trees.lc_2467_most_profitable_path_in_a_tree.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2467_MostProfitablePathInATree_Approach1}.
 * Problem: Most Profitable Path in a Tree - https://leetcode.com/problems/most-profitable-path-in-a-tree/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2467_MostProfitablePathInATree_Approach1Test {

    private final Solution2467_MostProfitablePathInATree_Approach1 solution = new Solution2467_MostProfitablePathInATree_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  edges = [[0,1],[1,2],[1,3],[3,4]], bob = 3, amount = [-2,4,2,-4,6]
        // Output: 6
        int[][] edges = new int[][]{{0, 1}, {1, 2}, {1, 3}, {3, 4}};
        int bob = 3;
        int[] amount = new int[]{-2, 4, 2, -4, 6};
        int expected = 6;

        int actual = solution.mostProfitablePath(edges, bob, amount);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  edges = [[0,1]], bob = 1, amount = [-7280,2350]
        // Output: -7280
        int[][] edges = new int[][]{{0, 1}};
        int bob = 1;
        int[] amount = new int[]{-7280, 2350};
        int expected = -7280;

        int actual = solution.mostProfitablePath(edges, bob, amount);

        assertEquals(expected, actual);
    }
}
