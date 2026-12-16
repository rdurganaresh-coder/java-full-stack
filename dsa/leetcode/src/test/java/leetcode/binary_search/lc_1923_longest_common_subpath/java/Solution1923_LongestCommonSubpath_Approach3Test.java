package leetcode.binary_search.lc_1923_longest_common_subpath.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1923_LongestCommonSubpath_Approach3}.
 * Problem: Longest Common Subpath - https://leetcode.com/problems/longest-common-subpath/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1923_LongestCommonSubpath_Approach3Test {

    private final Solution1923_LongestCommonSubpath_Approach3 solution = new Solution1923_LongestCommonSubpath_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3, paths = [[0],[1],[2]]
        // Output: 0
        int n = 3;
        int[][] paths = new int[][]{{0}, {1}, {2}};
        int expected = 0;

        int actual = solution.longestCommonSubpath(n, paths);

        assertEquals(expected, actual);
    }
}
