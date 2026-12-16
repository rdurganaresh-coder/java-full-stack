package leetcode.strings.lc_2559_count_vowel_strings_in_ranges.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2559_CountVowelStringsInRanges_Approach1}.
 * Problem: Count Vowel Strings in Ranges - https://leetcode.com/problems/count-vowel-strings-in-ranges/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2559_CountVowelStringsInRanges_Approach1Test {

    private final Solution2559_CountVowelStringsInRanges_Approach1 solution = new Solution2559_CountVowelStringsInRanges_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  words = ["aba","bcb","ece","aa","e"], queries = [[0,2],[1,4],[1,1]]
        // Output: [2,3,0]
        String[] words = new String[]{"aba", "bcb", "ece", "aa", "e"};
        int[][] queries = new int[][]{{0, 2}, {1, 4}, {1, 1}};
        int[] expected = new int[]{2, 3, 0};

        int[] actual = solution.vowelStrings(words, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  words = ["a","e","i"], queries = [[0,2],[0,1],[2,2]]
        // Output: [3,2,1]
        String[] words = new String[]{"a", "e", "i"};
        int[][] queries = new int[][]{{0, 2}, {0, 1}, {2, 2}};
        int[] expected = new int[]{3, 2, 1};

        int[] actual = solution.vowelStrings(words, queries);

        assertArrayEquals(expected, actual);
    }
}
