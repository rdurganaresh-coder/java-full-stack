package leetcode.trees.lc_3593_minimum_increments_to_equalize_leaf_paths.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach1}.
 * Problem: Minimum Increments to Equalize Leaf Paths - https://leetcode.com/problems/minimum-increments-to-equalize-leaf-paths/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach1Test {

    private final Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach1 solution = new Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3, edges = [[0,1],[0,2]], cost = [2,1,3]
        // Output: 1
        int n = 3;
        int[][] edges = new int[][]{{0, 1}, {0, 2}};
        int[] cost = new int[]{2, 1, 3};
        int expected = 1;

        int actual = solution.minIncrease(n, edges, cost);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3, edges = [[0,1],[1,2]], cost = [5,1,4]
        // Output: 0
        int n = 3;
        int[][] edges = new int[][]{{0, 1}, {1, 2}};
        int[] cost = new int[]{5, 1, 4};
        int expected = 0;

        int actual = solution.minIncrease(n, edges, cost);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 5, edges = [[0,4],[0,1],[1,2],[1,3]], cost = [3,4,1,1,7]
        // Output: 1
        int n = 5;
        int[][] edges = new int[][]{{0, 4}, {0, 1}, {1, 2}, {1, 3}};
        int[] cost = new int[]{3, 4, 1, 1, 7};
        int expected = 1;

        int actual = solution.minIncrease(n, edges, cost);

        assertEquals(expected, actual);
    }
}
