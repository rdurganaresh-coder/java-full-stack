package leetcode.dp.lc_3302_find_the_lexicographically_smallest_valid_sequence.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3302_FindTheLexicographicallySmallestValidSequence_Approach3}.
 * Problem: Find the Lexicographically Smallest Valid Sequence - https://leetcode.com/problems/find-the-lexicographically-smallest-valid-sequence/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3302_FindTheLexicographicallySmallestValidSequence_Approach3Test {

    private final Solution3302_FindTheLexicographicallySmallestValidSequence_Approach3 solution = new Solution3302_FindTheLexicographicallySmallestValidSequence_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  word1 = "vbcca", word2 = "abc"
        // Output: [0,1,2]
        String word1 = "vbcca";
        String word2 = "abc";
        int[] expected = new int[]{0, 1, 2};

        int[] actual = solution.validSequence(word1, word2);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  word1 = "bacdc", word2 = "abc"
        // Output: [1,2,4]
        String word1 = "bacdc";
        String word2 = "abc";
        int[] expected = new int[]{1, 2, 4};

        int[] actual = solution.validSequence(word1, word2);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  word1 = "aaaaaa", word2 = "aaabc"
        // Output: []
        String word1 = "aaaaaa";
        String word2 = "aaabc";
        int[] expected = new int[]{};

        int[] actual = solution.validSequence(word1, word2);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 4")
    void example4() {
        // Input:  word1 = "abc", word2 = "ab"
        // Output: [0,1]
        String word1 = "abc";
        String word2 = "ab";
        int[] expected = new int[]{0, 1};

        int[] actual = solution.validSequence(word1, word2);

        assertArrayEquals(expected, actual);
    }
}
