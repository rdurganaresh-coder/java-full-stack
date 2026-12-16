package leetcode.dp.lc_0712_minimum_ascii_delete_sum_for_two_strings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0712_MinimumAsciiDeleteSumForTwoStrings_Approach3}.
 * Problem: Minimum ASCII Delete Sum for Two Strings - https://leetcode.com/problems/minimum-ascii-delete-sum-for-two-strings/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0712_MinimumAsciiDeleteSumForTwoStrings_Approach3Test {

    private final Solution0712_MinimumAsciiDeleteSumForTwoStrings_Approach3 solution = new Solution0712_MinimumAsciiDeleteSumForTwoStrings_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s1 = "sea", s2 = "eat"
        // Output: 231
        String s1 = "sea";
        String s2 = "eat";
        int expected = 231;

        int actual = solution.minimumDeleteSum(s1, s2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s1 = "delete", s2 = "leet"
        // Output: 403
        String s1 = "delete";
        String s2 = "leet";
        int expected = 403;

        int actual = solution.minimumDeleteSum(s1, s2);

        assertEquals(expected, actual);
    }
}
