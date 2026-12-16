package leetcode.math_bits.lc_0564_find_the_closest_palindrome.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0564_FindTheClosestPalindrome_Approach2}.
 * Problem: Find the Closest Palindrome - https://leetcode.com/problems/find-the-closest-palindrome/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0564_FindTheClosestPalindrome_Approach2Test {

    private final Solution0564_FindTheClosestPalindrome_Approach2 solution = new Solution0564_FindTheClosestPalindrome_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = "123"
        // Output: "121"
        String n = "123";
        String expected = "121";

        String actual = solution.nearestPalindromic(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = "1"
        // Output: "0"
        String n = "1";
        String expected = "0";

        String actual = solution.nearestPalindromic(n);

        assertEquals(expected, actual);
    }
}
