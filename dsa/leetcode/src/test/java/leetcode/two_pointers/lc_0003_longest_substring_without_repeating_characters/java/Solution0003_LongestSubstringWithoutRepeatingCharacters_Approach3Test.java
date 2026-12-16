package leetcode.two_pointers.lc_0003_longest_substring_without_repeating_characters.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0003_LongestSubstringWithoutRepeatingCharacters_Approach3}.
 * Problem: Longest Substring Without Repeating Characters - https://leetcode.com/problems/longest-substring-without-repeating-characters/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0003_LongestSubstringWithoutRepeatingCharacters_Approach3Test {

    private final Solution0003_LongestSubstringWithoutRepeatingCharacters_Approach3 solution = new Solution0003_LongestSubstringWithoutRepeatingCharacters_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abcabcbb"
        // Output: 3
        String s = "abcabcbb";
        int expected = 3;

        int actual = solution.lengthOfLongestSubstring(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "bbbbb"
        // Output: 1
        String s = "bbbbb";
        int expected = 1;

        int actual = solution.lengthOfLongestSubstring(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "pwwkew"
        // Output: 3
        String s = "pwwkew";
        int expected = 3;

        int actual = solution.lengthOfLongestSubstring(s);

        assertEquals(expected, actual);
    }
}
