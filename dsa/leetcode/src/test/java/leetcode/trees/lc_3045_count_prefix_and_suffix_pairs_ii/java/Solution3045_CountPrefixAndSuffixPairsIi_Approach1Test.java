package leetcode.trees.lc_3045_count_prefix_and_suffix_pairs_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3045_CountPrefixAndSuffixPairsIi_Approach1}.
 * Problem: Count Prefix and Suffix Pairs II - https://leetcode.com/problems/count-prefix-and-suffix-pairs-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3045_CountPrefixAndSuffixPairsIi_Approach1Test {

    private final Solution3045_CountPrefixAndSuffixPairsIi_Approach1 solution = new Solution3045_CountPrefixAndSuffixPairsIi_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  words = ["a","aba","ababa","aa"]
        // Output: 4
        String[] words = new String[]{"a", "aba", "ababa", "aa"};
        long expected = 4L;

        long actual = solution.countPrefixSuffixPairs(words);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  words = ["pa","papa","ma","mama"]
        // Output: 2
        String[] words = new String[]{"pa", "papa", "ma", "mama"};
        long expected = 2L;

        long actual = solution.countPrefixSuffixPairs(words);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  words = ["abab","ab"]
        // Output: 0
        String[] words = new String[]{"abab", "ab"};
        long expected = 0L;

        long actual = solution.countPrefixSuffixPairs(words);

        assertEquals(expected, actual);
    }
}
