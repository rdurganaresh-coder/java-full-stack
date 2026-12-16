package leetcode.trees.lc_0720_longest_word_in_dictionary.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0720_LongestWordInDictionary_Approach1}.
 * Problem: Longest Word in Dictionary - https://leetcode.com/problems/longest-word-in-dictionary/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0720_LongestWordInDictionary_Approach1Test {

    private final Solution0720_LongestWordInDictionary_Approach1 solution = new Solution0720_LongestWordInDictionary_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  words = ["w","wo","wor","worl","world"]
        // Output: "world"
        String[] words = new String[]{"w", "wo", "wor", "worl", "world"};
        String expected = "world";

        String actual = solution.longestWord(words);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  words = ["a","banana","app","appl","ap","apply","apple"]
        // Output: "apple"
        String[] words = new String[]{"a", "banana", "app", "appl", "ap", "apply", "apple"};
        String expected = "apple";

        String actual = solution.longestWord(words);

        assertEquals(expected, actual);
    }
}
