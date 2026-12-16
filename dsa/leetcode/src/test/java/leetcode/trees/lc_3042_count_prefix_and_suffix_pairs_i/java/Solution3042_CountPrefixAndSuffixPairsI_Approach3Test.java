package leetcode.trees.lc_3042_count_prefix_and_suffix_pairs_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3042_CountPrefixAndSuffixPairsI_Approach3}.
 * Problem: Count Prefix and Suffix Pairs I - https://leetcode.com/problems/count-prefix-and-suffix-pairs-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3042_CountPrefixAndSuffixPairsI_Approach3Test {

    private final Solution3042_CountPrefixAndSuffixPairsI_Approach3 solution = new Solution3042_CountPrefixAndSuffixPairsI_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  words = ["a","aba","ababa","aa"]
        // Output: 4
        String[] words = new String[]{"a", "aba", "ababa", "aa"};
        int expected = 4;

        int actual = solution.countPrefixSuffixPairs(words);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  words = ["pa","papa","ma","mama"]
        // Output: 2
        String[] words = new String[]{"pa", "papa", "ma", "mama"};
        int expected = 2;

        int actual = solution.countPrefixSuffixPairs(words);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  words = ["abab","ab"]
        // Output: 0
        String[] words = new String[]{"abab", "ab"};
        int expected = 0;

        int actual = solution.countPrefixSuffixPairs(words);

        assertEquals(expected, actual);
    }
}
