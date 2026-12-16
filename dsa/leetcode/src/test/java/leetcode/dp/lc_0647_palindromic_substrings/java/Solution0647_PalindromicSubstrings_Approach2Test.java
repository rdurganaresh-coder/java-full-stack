package leetcode.dp.lc_0647_palindromic_substrings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0647_PalindromicSubstrings_Approach2}.
 * Problem: Palindromic Substrings - https://leetcode.com/problems/palindromic-substrings/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0647_PalindromicSubstrings_Approach2Test {

    private final Solution0647_PalindromicSubstrings_Approach2 solution = new Solution0647_PalindromicSubstrings_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abc"
        // Output: 3
        String s = "abc";
        int expected = 3;

        int actual = solution.countSubstrings(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "aaa"
        // Output: 6
        String s = "aaa";
        int expected = 6;

        int actual = solution.countSubstrings(s);

        assertEquals(expected, actual);
    }
}
