package leetcode.math_bits.lc_2506_count_pairs_of_similar_strings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2506_CountPairsOfSimilarStrings_Approach1}.
 * Problem: Count Pairs Of Similar Strings - https://leetcode.com/problems/count-pairs-of-similar-strings/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2506_CountPairsOfSimilarStrings_Approach1Test {

    private final Solution2506_CountPairsOfSimilarStrings_Approach1 solution = new Solution2506_CountPairsOfSimilarStrings_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  words = ["aba","aabb","abcd","bac","aabc"]
        // Output: 2
        String[] words = new String[]{"aba", "aabb", "abcd", "bac", "aabc"};
        int expected = 2;

        int actual = solution.similarPairs(words);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  words = ["aabb","ab","ba"]
        // Output: 3
        String[] words = new String[]{"aabb", "ab", "ba"};
        int expected = 3;

        int actual = solution.similarPairs(words);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  words = ["nba","cba","dba"]
        // Output: 0
        String[] words = new String[]{"nba", "cba", "dba"};
        int expected = 0;

        int actual = solution.similarPairs(words);

        assertEquals(expected, actual);
    }
}
