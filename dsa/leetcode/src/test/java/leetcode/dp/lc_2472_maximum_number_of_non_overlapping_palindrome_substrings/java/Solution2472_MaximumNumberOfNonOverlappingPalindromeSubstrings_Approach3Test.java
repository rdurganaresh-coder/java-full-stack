package leetcode.dp.lc_2472_maximum_number_of_non_overlapping_palindrome_substrings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2472_MaximumNumberOfNonOverlappingPalindromeSubstrings_Approach3}.
 * Problem: Maximum Number of Non-overlapping Palindrome Substrings - https://leetcode.com/problems/maximum-number-of-non-overlapping-palindrome-substrings/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2472_MaximumNumberOfNonOverlappingPalindromeSubstrings_Approach3Test {

    private final Solution2472_MaximumNumberOfNonOverlappingPalindromeSubstrings_Approach3 solution = new Solution2472_MaximumNumberOfNonOverlappingPalindromeSubstrings_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abaccdbbd", k = 3
        // Output: 2
        String s = "abaccdbbd";
        int k = 3;
        int expected = 2;

        int actual = solution.maxPalindromes(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "adbcda", k = 2
        // Output: 0
        String s = "adbcda";
        int k = 2;
        int expected = 0;

        int actual = solution.maxPalindromes(s, k);

        assertEquals(expected, actual);
    }
}
