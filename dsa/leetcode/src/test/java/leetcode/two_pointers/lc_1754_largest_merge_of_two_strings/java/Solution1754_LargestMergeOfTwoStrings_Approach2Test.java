package leetcode.two_pointers.lc_1754_largest_merge_of_two_strings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1754_LargestMergeOfTwoStrings_Approach2}.
 * Problem: Largest Merge Of Two Strings - https://leetcode.com/problems/largest-merge-of-two-strings/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1754_LargestMergeOfTwoStrings_Approach2Test {

    private final Solution1754_LargestMergeOfTwoStrings_Approach2 solution = new Solution1754_LargestMergeOfTwoStrings_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  word1 = "cabaa", word2 = "bcaaa"
        // Output: "cbcabaaaaa"
        String word1 = "cabaa";
        String word2 = "bcaaa";
        String expected = "cbcabaaaaa";

        String actual = solution.largestMerge(word1, word2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  word1 = "abcabc", word2 = "abdcaba"
        // Output: "abdcabcabcaba"
        String word1 = "abcabc";
        String word2 = "abdcaba";
        String expected = "abdcabcabcaba";

        String actual = solution.largestMerge(word1, word2);

        assertEquals(expected, actual);
    }
}
