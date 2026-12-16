package leetcode.math_bits.lc_1371_find_the_longest_substring_containing_vowels_in_even_counts.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1371_FindTheLongestSubstringContainingVowelsInEvenCounts_Approach1}.
 * Problem: Find the Longest Substring Containing Vowels in Even Counts - https://leetcode.com/problems/find-the-longest-substring-containing-vowels-in-even-counts/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1371_FindTheLongestSubstringContainingVowelsInEvenCounts_Approach1Test {

    private final Solution1371_FindTheLongestSubstringContainingVowelsInEvenCounts_Approach1 solution = new Solution1371_FindTheLongestSubstringContainingVowelsInEvenCounts_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "eleetminicoworoep"
        // Output: 13
        String s = "eleetminicoworoep";
        int expected = 13;

        int actual = solution.findTheLongestSubstring(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "leetcodeisgreat"
        // Output: 5
        String s = "leetcodeisgreat";
        int expected = 5;

        int actual = solution.findTheLongestSubstring(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "bcbcbc"
        // Output: 6
        String s = "bcbcbc";
        int expected = 6;

        int actual = solution.findTheLongestSubstring(s);

        assertEquals(expected, actual);
    }
}
