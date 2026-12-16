package leetcode.trees.lc_2416_sum_of_prefix_scores_of_strings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2416_SumOfPrefixScoresOfStrings}.
 * Problem: Sum of Prefix Scores of Strings - https://leetcode.com/problems/sum-of-prefix-scores-of-strings/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2416_SumOfPrefixScoresOfStringsTest {

    private final Solution2416_SumOfPrefixScoresOfStrings solution = new Solution2416_SumOfPrefixScoresOfStrings();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  words = ["abc","ab","bc","b"]
        // Output: [5,4,3,2]
        String[] words = new String[]{"abc", "ab", "bc", "b"};
        int[] expected = new int[]{5, 4, 3, 2};

        int[] actual = solution.sumPrefixScores(words);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  words = ["abcd"]
        // Output: [4]
        String[] words = new String[]{"abcd"};
        int[] expected = new int[]{4};

        int[] actual = solution.sumPrefixScores(words);

        assertArrayEquals(expected, actual);
    }
}
