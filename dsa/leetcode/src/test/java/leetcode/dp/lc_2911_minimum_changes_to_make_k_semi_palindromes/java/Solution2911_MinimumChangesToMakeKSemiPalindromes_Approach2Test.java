package leetcode.dp.lc_2911_minimum_changes_to_make_k_semi_palindromes.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2911_MinimumChangesToMakeKSemiPalindromes_Approach2}.
 * Problem: Minimum Changes to Make K Semi-palindromes - https://leetcode.com/problems/minimum-changes-to-make-k-semi-palindromes/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2911_MinimumChangesToMakeKSemiPalindromes_Approach2Test {

    private final Solution2911_MinimumChangesToMakeKSemiPalindromes_Approach2 solution = new Solution2911_MinimumChangesToMakeKSemiPalindromes_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abcac", k = 2
        // Output: 1
        String s = "abcac";
        int k = 2;
        int expected = 1;

        int actual = solution.minimumChanges(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abcdef", k = 2
        // Output: 2
        String s = "abcdef";
        int k = 2;
        int expected = 2;

        int actual = solution.minimumChanges(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "aabbaa", k = 3
        // Output: 0
        String s = "aabbaa";
        int k = 3;
        int expected = 0;

        int actual = solution.minimumChanges(s, k);

        assertEquals(expected, actual);
    }
}
