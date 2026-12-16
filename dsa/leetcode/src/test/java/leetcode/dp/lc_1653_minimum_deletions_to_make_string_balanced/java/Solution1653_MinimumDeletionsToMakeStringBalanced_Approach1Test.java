package leetcode.dp.lc_1653_minimum_deletions_to_make_string_balanced.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1653_MinimumDeletionsToMakeStringBalanced_Approach1}.
 * Problem: Minimum Deletions to Make String Balanced - https://leetcode.com/problems/minimum-deletions-to-make-string-balanced/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1653_MinimumDeletionsToMakeStringBalanced_Approach1Test {

    private final Solution1653_MinimumDeletionsToMakeStringBalanced_Approach1 solution = new Solution1653_MinimumDeletionsToMakeStringBalanced_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "aababbab"
        // Output: 2
        String s = "aababbab";
        int expected = 2;

        int actual = solution.minimumDeletions(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "bbaaaaabb"
        // Output: 2
        String s = "bbaaaaabb";
        int expected = 2;

        int actual = solution.minimumDeletions(s);

        assertEquals(expected, actual);
    }
}
