package leetcode.trees.lc_3425_longest_special_path.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3425_LongestSpecialPath_Approach2}.
 * Problem: Longest Special Path - https://leetcode.com/problems/longest-special-path/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3425_LongestSpecialPath_Approach2Test {

    private final Solution3425_LongestSpecialPath_Approach2 solution = new Solution3425_LongestSpecialPath_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  edges = [[0,1,2],[1,2,3],[1,3,5],[1,4,4],[2,5,6]], nums = [2,1,2,1,3,1]
        // Output: [6,2]
        int[][] edges = new int[][]{{0, 1, 2}, {1, 2, 3}, {1, 3, 5}, {1, 4, 4}, {2, 5, 6}};
        int[] nums = new int[]{2, 1, 2, 1, 3, 1};
        int[] expected = new int[]{6, 2};

        int[] actual = solution.longestSpecialPath(edges, nums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  edges = [[1,0,8]], nums = [2,2]
        // Output: [0,1]
        int[][] edges = new int[][]{{1, 0, 8}};
        int[] nums = new int[]{2, 2};
        int[] expected = new int[]{0, 1};

        int[] actual = solution.longestSpecialPath(edges, nums);

        assertArrayEquals(expected, actual);
    }
}
