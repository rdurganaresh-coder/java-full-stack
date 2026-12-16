package leetcode.dp.lc_0764_largest_plus_sign.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0764_LargestPlusSign_Approach1}.
 * Problem: Largest Plus Sign - https://leetcode.com/problems/largest-plus-sign/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0764_LargestPlusSign_Approach1Test {

    private final Solution0764_LargestPlusSign_Approach1 solution = new Solution0764_LargestPlusSign_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 5, mines = [[4,2]]
        // Output: 2
        int N = 5;
        int[][] mines = new int[][]{{4, 2}};
        int expected = 2;

        int actual = solution.orderOfLargestPlusSign(N, mines);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 1, mines = [[0,0]]
        // Output: 0
        int N = 1;
        int[][] mines = new int[][]{{0, 0}};
        int expected = 0;

        int actual = solution.orderOfLargestPlusSign(N, mines);

        assertEquals(expected, actual);
    }
}
