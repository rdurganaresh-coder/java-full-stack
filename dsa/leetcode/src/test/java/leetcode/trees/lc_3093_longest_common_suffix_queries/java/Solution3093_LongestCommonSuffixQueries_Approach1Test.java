package leetcode.trees.lc_3093_longest_common_suffix_queries.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3093_LongestCommonSuffixQueries_Approach1}.
 * Problem: Longest Common Suffix Queries - https://leetcode.com/problems/longest-common-suffix-queries/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3093_LongestCommonSuffixQueries_Approach1Test {

    private final Solution3093_LongestCommonSuffixQueries_Approach1 solution = new Solution3093_LongestCommonSuffixQueries_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  wordsContainer = ["abcd","bcd","xbcd"], wordsQuery = ["cd","bcd","xyz"]
        // Output: [1,1,1]
        String[] wordsContainer = new String[]{"abcd", "bcd", "xbcd"};
        String[] wordsQuery = new String[]{"cd", "bcd", "xyz"};
        int[] expected = new int[]{1, 1, 1};

        int[] actual = solution.stringIndices(wordsContainer, wordsQuery);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  wordsContainer = ["abcdefgh","poiuygh","ghghgh"], wordsQuery = ["gh","acbfgh","acbfegh"]
        // Output: [2,0,2]
        String[] wordsContainer = new String[]{"abcdefgh", "poiuygh", "ghghgh"};
        String[] wordsQuery = new String[]{"gh", "acbfgh", "acbfegh"};
        int[] expected = new int[]{2, 0, 2};

        int[] actual = solution.stringIndices(wordsContainer, wordsQuery);

        assertArrayEquals(expected, actual);
    }
}
