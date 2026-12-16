package leetcode.stacks_queues.lc_1081_smallest_subsequence_of_distinct_characters.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1081_SmallestSubsequenceOfDistinctCharacters_Approach3}.
 * Problem: Smallest Subsequence of Distinct Characters - https://leetcode.com/problems/smallest-subsequence-of-distinct-characters/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1081_SmallestSubsequenceOfDistinctCharacters_Approach3Test {

    private final Solution1081_SmallestSubsequenceOfDistinctCharacters_Approach3 solution = new Solution1081_SmallestSubsequenceOfDistinctCharacters_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "bcabc"
        // Output: "abc"
        String s = "bcabc";
        String expected = "abc";

        String actual = solution.smallestSubsequence(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "cbacdcbc"
        // Output: "acdb"
        String s = "cbacdcbc";
        String expected = "acdb";

        String actual = solution.smallestSubsequence(s);

        assertEquals(expected, actual);
    }
}
