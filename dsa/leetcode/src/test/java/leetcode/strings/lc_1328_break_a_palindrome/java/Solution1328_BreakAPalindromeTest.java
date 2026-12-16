package leetcode.strings.lc_1328_break_a_palindrome.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1328_BreakAPalindrome}.
 * Problem: Break a Palindrome - https://leetcode.com/problems/break-a-palindrome/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1328_BreakAPalindromeTest {

    private final Solution1328_BreakAPalindrome solution = new Solution1328_BreakAPalindrome();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  palindrome = "abccba"
        // Output: "aaccba"
        String str = "abccba";
        String expected = "aaccba";

        String actual = solution.breakPalindrome(str);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  palindrome = "a"
        // Output: ""
        String str = "a";
        String expected = "";

        String actual = solution.breakPalindrome(str);

        assertEquals(expected, actual);
    }
}
