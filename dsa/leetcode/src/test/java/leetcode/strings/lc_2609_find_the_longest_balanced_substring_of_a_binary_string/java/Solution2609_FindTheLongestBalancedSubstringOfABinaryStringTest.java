package leetcode.strings.lc_2609_find_the_longest_balanced_substring_of_a_binary_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2609_FindTheLongestBalancedSubstringOfABinaryString}.
 * Problem: Find the Longest Balanced Substring of a Binary String - https://leetcode.com/problems/find-the-longest-balanced-substring-of-a-binary-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2609_FindTheLongestBalancedSubstringOfABinaryStringTest {

    private final Solution2609_FindTheLongestBalancedSubstringOfABinaryString solution = new Solution2609_FindTheLongestBalancedSubstringOfABinaryString();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "01000111"
        // Output: 6
        String s = "01000111";
        int expected = 6;

        int actual = solution.findTheLongestBalancedSubstring(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "00111"
        // Output: 4
        String s = "00111";
        int expected = 4;

        int actual = solution.findTheLongestBalancedSubstring(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "111"
        // Output: 0
        String s = "111";
        int expected = 0;

        int actual = solution.findTheLongestBalancedSubstring(s);

        assertEquals(expected, actual);
    }
}
