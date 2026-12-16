package leetcode.math_bits.lc_3518_smallest_palindromic_rearrangement_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3518_SmallestPalindromicRearrangementIi_Approach1}.
 * Problem: Smallest Palindromic Rearrangement II - https://leetcode.com/problems/smallest-palindromic-rearrangement-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3518_SmallestPalindromicRearrangementIi_Approach1Test {

    private final Solution3518_SmallestPalindromicRearrangementIi_Approach1 solution = new Solution3518_SmallestPalindromicRearrangementIi_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abba", k = 2
        // Output: "baab"
        String s = "abba";
        long k = 2L;
        String expected = "baab";

        String actual = solution.smallestPalindrome(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "aa", k = 2
        // Output: ""
        String s = "aa";
        long k = 2L;
        String expected = "";

        String actual = solution.smallestPalindrome(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "bacab", k = 1
        // Output: "abcba"
        String s = "bacab";
        long k = 1L;
        String expected = "abcba";

        String actual = solution.smallestPalindrome(s, k);

        assertEquals(expected, actual);
    }
}
