package leetcode.two_pointers.lc_0395_longest_substring_with_at_least_k_repeating_characters.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0395_LongestSubstringWithAtLeastKRepeatingCharacters_Approach2}.
 * Problem: Longest Substring with At Least K Repeating Characters - https://leetcode.com/problems/longest-substring-with-at-least-k-repeating-characters/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0395_LongestSubstringWithAtLeastKRepeatingCharacters_Approach2Test {

    private final Solution0395_LongestSubstringWithAtLeastKRepeatingCharacters_Approach2 solution = new Solution0395_LongestSubstringWithAtLeastKRepeatingCharacters_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "aaabb", k = 3
        // Output: 3
        String s = "aaabb";
        int k = 3;
        int expected = 3;

        int actual = solution.longestSubstring(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "ababbc", k = 2
        // Output: 5
        String s = "ababbc";
        int k = 2;
        int expected = 5;

        int actual = solution.longestSubstring(s, k);

        assertEquals(expected, actual);
    }
}
