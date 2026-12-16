package leetcode.math_bits.lc_0009_palindrome_number.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0009_PalindromeNumber_Approach2}.
 * Problem: Palindrome Number - https://leetcode.com/problems/palindrome-number/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0009_PalindromeNumber_Approach2Test {

    private final Solution0009_PalindromeNumber_Approach2 solution = new Solution0009_PalindromeNumber_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  x = 121
        // Output: true
        int x = 121;
        boolean expected = true;

        boolean actual = solution.isPalindrome(x);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  x = -121
        // Output: false
        int x = -121;
        boolean expected = false;

        boolean actual = solution.isPalindrome(x);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  x = 10
        // Output: false
        int x = 10;
        boolean expected = false;

        boolean actual = solution.isPalindrome(x);

        assertEquals(expected, actual);
    }
}
