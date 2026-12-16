package leetcode.trees.lc_0792_number_of_matching_subsequences.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0792_NumberOfMatchingSubsequences}.
 * Problem: Number of Matching Subsequences - https://leetcode.com/problems/number-of-matching-subsequences/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0792_NumberOfMatchingSubsequencesTest {

    private final Solution0792_NumberOfMatchingSubsequences solution = new Solution0792_NumberOfMatchingSubsequences();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abcde", words = ["a","bb","acd","ace"]
        // Output: 3
        String s = "abcde";
        String[] words = new String[]{"a", "bb", "acd", "ace"};
        int expected = 3;

        int actual = solution.numMatchingSubseq(s, words);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "dsahjpjauf", words = ["ahjpjau","ja","ahbwzgqnuk","tnmlanowax"]
        // Output: 2
        String s = "dsahjpjauf";
        String[] words = new String[]{"ahjpjau", "ja", "ahbwzgqnuk", "tnmlanowax"};
        int expected = 2;

        int actual = solution.numMatchingSubseq(s, words);

        assertEquals(expected, actual);
    }
}
