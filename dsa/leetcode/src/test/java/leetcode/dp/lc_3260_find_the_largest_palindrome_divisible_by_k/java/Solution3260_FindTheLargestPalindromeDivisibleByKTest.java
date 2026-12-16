package leetcode.dp.lc_3260_find_the_largest_palindrome_divisible_by_k.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3260_FindTheLargestPalindromeDivisibleByK}.
 * Problem: Find the Largest Palindrome Divisible by K - https://leetcode.com/problems/find-the-largest-palindrome-divisible-by-k/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3260_FindTheLargestPalindromeDivisibleByKTest {

    private final Solution3260_FindTheLargestPalindromeDivisibleByK solution = new Solution3260_FindTheLargestPalindromeDivisibleByK();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3, k = 5
        // Output: "595"
        int n = 3;
        int k = 5;
        String expected = "595";

        String actual = solution.largestPalindrome(n, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 1, k = 4
        // Output: "8"
        int n = 1;
        int k = 4;
        String expected = "8";

        String actual = solution.largestPalindrome(n, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 5, k = 6
        // Output: "89898"
        int n = 5;
        int k = 6;
        String expected = "89898";

        String actual = solution.largestPalindrome(n, k);

        assertEquals(expected, actual);
    }
}
