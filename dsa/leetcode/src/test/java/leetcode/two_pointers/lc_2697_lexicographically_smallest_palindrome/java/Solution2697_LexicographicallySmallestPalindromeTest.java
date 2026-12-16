package leetcode.two_pointers.lc_2697_lexicographically_smallest_palindrome.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2697_LexicographicallySmallestPalindrome}.
 * Problem: Lexicographically Smallest Palindrome - https://leetcode.com/problems/lexicographically-smallest-palindrome/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2697_LexicographicallySmallestPalindromeTest {

    private final Solution2697_LexicographicallySmallestPalindrome solution = new Solution2697_LexicographicallySmallestPalindrome();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "egcfe"
        // Output: "efcfe"
        String s = "egcfe";
        String expected = "efcfe";

        String actual = solution.makeSmallestPalindrome(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abcd"
        // Output: "abba"
        String s = "abcd";
        String expected = "abba";

        String actual = solution.makeSmallestPalindrome(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "seven"
        // Output: "neven"
        String s = "seven";
        String expected = "neven";

        String actual = solution.makeSmallestPalindrome(s);

        assertEquals(expected, actual);
    }
}
