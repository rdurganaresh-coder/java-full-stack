package leetcode.trees.lc_2213_longest_substring_of_one_repeating_character.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2213_LongestSubstringOfOneRepeatingCharacter_Approach3}.
 * Problem: Longest Substring of One Repeating Character - https://leetcode.com/problems/longest-substring-of-one-repeating-character/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2213_LongestSubstringOfOneRepeatingCharacter_Approach3Test {

    private final Solution2213_LongestSubstringOfOneRepeatingCharacter_Approach3 solution = new Solution2213_LongestSubstringOfOneRepeatingCharacter_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "babacc", queryCharacters = "bcb", queryIndices = [1,3,3]
        // Output: [3,3,4]
        String s = "babacc";
        String queryCharacters = "bcb";
        int[] queryIndices = new int[]{1, 3, 3};
        int[] expected = new int[]{3, 3, 4};

        int[] actual = solution.longestRepeating(s, queryCharacters, queryIndices);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abyzz", queryCharacters = "aa", queryIndices = [2,1]
        // Output: [2,3]
        String s = "abyzz";
        String queryCharacters = "aa";
        int[] queryIndices = new int[]{2, 1};
        int[] expected = new int[]{2, 3};

        int[] actual = solution.longestRepeating(s, queryCharacters, queryIndices);

        assertArrayEquals(expected, actual);
    }
}
