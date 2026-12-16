package leetcode.trees.lc_3544_subtree_inversion_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3544_SubtreeInversionSum_Approach1}.
 * Problem: Subtree Inversion Sum - https://leetcode.com/problems/subtree-inversion-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3544_SubtreeInversionSum_Approach1Test {

    private final Solution3544_SubtreeInversionSum_Approach1 solution = new Solution3544_SubtreeInversionSum_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  edges = [[0,1],[0,2],[1,3],[1,4],[2,5],[2,6]], nums = [4,-8,-6,3,7,-2,5], k = 2
        // Output: 27
        int[][] edges = new int[][]{{0, 1}, {0, 2}, {1, 3}, {1, 4}, {2, 5}, {2, 6}};
        int[] nums = new int[]{4, -8, -6, 3, 7, -2, 5};
        int k = 2;
        long expected = 27L;

        long actual = solution.subtreeInversionSum(edges, nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  edges = [[0,1],[1,2],[2,3],[3,4]], nums = [-1,3,-2,4,-5], k = 2
        // Output: 9
        int[][] edges = new int[][]{{0, 1}, {1, 2}, {2, 3}, {3, 4}};
        int[] nums = new int[]{-1, 3, -2, 4, -5};
        int k = 2;
        long expected = 9L;

        long actual = solution.subtreeInversionSum(edges, nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  edges = [[0,1],[0,2]], nums = [0,-1,-2], k = 3
        // Output: 3
        int[][] edges = new int[][]{{0, 1}, {0, 2}};
        int[] nums = new int[]{0, -1, -2};
        int k = 3;
        long expected = 3L;

        long actual = solution.subtreeInversionSum(edges, nums, k);

        assertEquals(expected, actual);
    }
}
