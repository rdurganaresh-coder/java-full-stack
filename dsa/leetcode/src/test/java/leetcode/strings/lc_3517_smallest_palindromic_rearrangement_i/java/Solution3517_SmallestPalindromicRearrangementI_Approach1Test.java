package leetcode.strings.lc_3517_smallest_palindromic_rearrangement_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3517_SmallestPalindromicRearrangementI_Approach1}.
 * Problem: Smallest Palindromic Rearrangement I - https://leetcode.com/problems/smallest-palindromic-rearrangement-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3517_SmallestPalindromicRearrangementI_Approach1Test {

    private final Solution3517_SmallestPalindromicRearrangementI_Approach1 solution = new Solution3517_SmallestPalindromicRearrangementI_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "z"
        // Output: "z"
        String s = "z";
        String expected = "z";

        String actual = solution.smallestPalindrome(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "babab"
        // Output: "abbba"
        String s = "babab";
        String expected = "abbba";

        String actual = solution.smallestPalindrome(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "daccad"
        // Output: "acddca"
        String s = "daccad";
        String expected = "acddca";

        String actual = solution.smallestPalindrome(s);

        assertEquals(expected, actual);
    }
}
