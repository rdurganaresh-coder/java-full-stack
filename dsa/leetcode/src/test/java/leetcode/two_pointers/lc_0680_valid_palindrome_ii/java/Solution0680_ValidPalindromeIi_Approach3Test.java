package leetcode.two_pointers.lc_0680_valid_palindrome_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0680_ValidPalindromeIi_Approach3}.
 * Problem: Valid Palindrome II - https://leetcode.com/problems/valid-palindrome-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0680_ValidPalindromeIi_Approach3Test {

    private final Solution0680_ValidPalindromeIi_Approach3 solution = new Solution0680_ValidPalindromeIi_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "aba"
        // Output: true
        String s = "aba";
        boolean expected = true;

        boolean actual = solution.validPalindrome(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abca"
        // Output: true
        String s = "abca";
        boolean expected = true;

        boolean actual = solution.validPalindrome(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "abc"
        // Output: false
        String s = "abc";
        boolean expected = false;

        boolean actual = solution.validPalindrome(s);

        assertEquals(expected, actual);
    }
}
