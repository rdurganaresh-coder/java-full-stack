package leetcode.two_pointers.lc_0125_valid_palindrome.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0125_ValidPalindrome_Approach3}.
 * Problem: Valid Palindrome - https://leetcode.com/problems/valid-palindrome/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0125_ValidPalindrome_Approach3Test {

    private final Solution0125_ValidPalindrome_Approach3 solution = new Solution0125_ValidPalindrome_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "A man, a plan, a canal: Panama"
        // Output: true
        String s = "A man, a plan, a canal: Panama";
        boolean expected = true;

        boolean actual = solution.isPalindrome(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "race a car"
        // Output: false
        String s = "race a car";
        boolean expected = false;

        boolean actual = solution.isPalindrome(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = " "
        // Output: true
        String s = " ";
        boolean expected = true;

        boolean actual = solution.isPalindrome(s);

        assertEquals(expected, actual);
    }
}
