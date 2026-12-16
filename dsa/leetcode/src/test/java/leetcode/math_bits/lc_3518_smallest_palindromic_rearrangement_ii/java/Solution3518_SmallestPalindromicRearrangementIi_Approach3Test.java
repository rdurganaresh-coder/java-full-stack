package leetcode.math_bits.lc_3518_smallest_palindromic_rearrangement_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3518_SmallestPalindromicRearrangementIi_Approach3}.
 * Problem: Smallest Palindromic Rearrangement II - https://leetcode.com/problems/smallest-palindromic-rearrangement-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3518_SmallestPalindromicRearrangementIi_Approach3Test {

    private final Solution3518_SmallestPalindromicRearrangementIi_Approach3 solution = new Solution3518_SmallestPalindromicRearrangementIi_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abba", k = 2
        // Output: "baab"
        String inputStr = "abba";
        int K = 2;
        String expected = "baab";

        String actual = solution.smallestPalindrome(inputStr, K);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "aa", k = 2
        // Output: ""
        String inputStr = "aa";
        int K = 2;
        String expected = "";

        String actual = solution.smallestPalindrome(inputStr, K);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "bacab", k = 1
        // Output: "abcba"
        String inputStr = "bacab";
        int K = 1;
        String expected = "abcba";

        String actual = solution.smallestPalindrome(inputStr, K);

        assertEquals(expected, actual);
    }
}
