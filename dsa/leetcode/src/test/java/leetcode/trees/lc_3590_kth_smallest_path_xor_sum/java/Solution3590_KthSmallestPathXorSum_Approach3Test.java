package leetcode.trees.lc_3590_kth_smallest_path_xor_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3590_KthSmallestPathXorSum_Approach3}.
 * Problem: Kth Smallest Path XOR Sum - https://leetcode.com/problems/kth-smallest-path-xor-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3590_KthSmallestPathXorSum_Approach3Test {

    private final Solution3590_KthSmallestPathXorSum_Approach3 solution = new Solution3590_KthSmallestPathXorSum_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  par = [-1,0,0], vals = [1,1,1], queries = [[0,1],[0,2],[0,3]]
        // Output: [0,1,-1]
        int[] par = new int[]{-1, 0, 0};
        int[] vals = new int[]{1, 1, 1};
        int[][] queries = new int[][]{{0, 1}, {0, 2}, {0, 3}};
        int[] expected = new int[]{0, 1, -1};

        int[] actual = solution.kthSmallest(par, vals, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  par = [-1,0,1], vals = [5,2,7], queries = [[0,1],[1,2],[1,3],[2,1]]
        // Output: [0,7,-1,0]
        int[] par = new int[]{-1, 0, 1};
        int[] vals = new int[]{5, 2, 7};
        int[][] queries = new int[][]{{0, 1}, {1, 2}, {1, 3}, {2, 1}};
        int[] expected = new int[]{0, 7, -1, 0};

        int[] actual = solution.kthSmallest(par, vals, queries);

        assertArrayEquals(expected, actual);
    }
}
