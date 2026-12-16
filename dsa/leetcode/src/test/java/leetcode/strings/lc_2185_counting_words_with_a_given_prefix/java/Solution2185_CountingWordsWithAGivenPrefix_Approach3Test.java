package leetcode.strings.lc_2185_counting_words_with_a_given_prefix.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2185_CountingWordsWithAGivenPrefix_Approach3}.
 * Problem: Counting Words With a Given Prefix - https://leetcode.com/problems/counting-words-with-a-given-prefix/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2185_CountingWordsWithAGivenPrefix_Approach3Test {

    private final Solution2185_CountingWordsWithAGivenPrefix_Approach3 solution = new Solution2185_CountingWordsWithAGivenPrefix_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  words = ["pay","attention","practice","attend"], pref = "at"
        // Output: 2
        String[] words = new String[]{"pay", "attention", "practice", "attend"};
        String pref = "at";
        int expected = 2;

        int actual = solution.prefixCount(words, pref);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  words = ["leetcode","win","loops","success"], pref = "code"
        // Output: 0
        String[] words = new String[]{"leetcode", "win", "loops", "success"};
        String pref = "code";
        int expected = 0;

        int actual = solution.prefixCount(words, pref);

        assertEquals(expected, actual);
    }
}
