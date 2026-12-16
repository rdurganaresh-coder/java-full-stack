package leetcode.two_pointers.lc_1768_merge_strings_alternately.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1768_MergeStringsAlternately_Approach3}.
 * Problem: Merge Strings Alternately - https://leetcode.com/problems/merge-strings-alternately/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1768_MergeStringsAlternately_Approach3Test {

    private final Solution1768_MergeStringsAlternately_Approach3 solution = new Solution1768_MergeStringsAlternately_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  word1 = "abc", word2 = "pqr"
        // Output: "apbqcr"
        String word1 = "abc";
        String word2 = "pqr";
        String expected = "apbqcr";

        String actual = solution.mergeAlternately(word1, word2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  word1 = "ab", word2 = "pqrs"
        // Output: "apbqrs"
        String word1 = "ab";
        String word2 = "pqrs";
        String expected = "apbqrs";

        String actual = solution.mergeAlternately(word1, word2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  word1 = "abcd", word2 = "pq"
        // Output: "apbqcd"
        String word1 = "abcd";
        String word2 = "pq";
        String expected = "apbqcd";

        String actual = solution.mergeAlternately(word1, word2);

        assertEquals(expected, actual);
    }
}
