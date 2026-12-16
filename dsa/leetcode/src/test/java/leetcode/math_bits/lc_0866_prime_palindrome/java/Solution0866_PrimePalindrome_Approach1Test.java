package leetcode.math_bits.lc_0866_prime_palindrome.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0866_PrimePalindrome_Approach1}.
 * Problem: Prime Palindrome - https://leetcode.com/problems/prime-palindrome/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0866_PrimePalindrome_Approach1Test {

    private final Solution0866_PrimePalindrome_Approach1 solution = new Solution0866_PrimePalindrome_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 6
        // Output: 7
        int n = 6;
        int expected = 7;

        int actual = solution.primePalindrome(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 8
        // Output: 11
        int n = 8;
        int expected = 11;

        int actual = solution.primePalindrome(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 13
        // Output: 101
        int n = 13;
        int expected = 101;

        int actual = solution.primePalindrome(n);

        assertEquals(expected, actual);
    }
}
