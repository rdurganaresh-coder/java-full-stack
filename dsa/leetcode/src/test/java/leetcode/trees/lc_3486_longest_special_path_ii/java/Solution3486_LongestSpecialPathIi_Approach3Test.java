package leetcode.trees.lc_3486_longest_special_path_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3486_LongestSpecialPathIi_Approach3}.
 * Problem: Longest Special Path II - https://leetcode.com/problems/longest-special-path-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3486_LongestSpecialPathIi_Approach3Test {

    private final Solution3486_LongestSpecialPathIi_Approach3 solution = new Solution3486_LongestSpecialPathIi_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  edges = [[0,1,1],[1,2,3],[1,3,1],[2,4,6],[4,7,2],[3,5,2],[3,6,5],[6,8,3]], nums = [1,1,0,3,1,2,1,1,0]
        // Output: [9,3]
        int[][] edges = new int[][]{{0, 1, 1}, {1, 2, 3}, {1, 3, 1}, {2, 4, 6}, {4, 7, 2}, {3, 5, 2}, {3, 6, 5}, {6, 8, 3}};
        int[] values = new int[]{1, 1, 0, 3, 1, 2, 1, 1, 0};
        int[] expected = new int[]{9, 3};

        int[] actual = solution.longestSpecialPath(edges, values);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  edges = [[1,0,3],[0,2,4],[0,3,5]], nums = [1,1,0,2]
        // Output: [5,2]
        int[][] edges = new int[][]{{1, 0, 3}, {0, 2, 4}, {0, 3, 5}};
        int[] values = new int[]{1, 1, 0, 2};
        int[] expected = new int[]{5, 2};

        int[] actual = solution.longestSpecialPath(edges, values);

        assertArrayEquals(expected, actual);
    }
}
