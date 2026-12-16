package leetcode.trees.lc_3485_longest_common_prefix_of_k_strings_after_removal.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3485_LongestCommonPrefixOfKStringsAfterRemoval_Approach1}.
 * Problem: Longest Common Prefix of K Strings After Removal - https://leetcode.com/problems/longest-common-prefix-of-k-strings-after-removal/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3485_LongestCommonPrefixOfKStringsAfterRemoval_Approach1Test {

    private final Solution3485_LongestCommonPrefixOfKStringsAfterRemoval_Approach1 solution = new Solution3485_LongestCommonPrefixOfKStringsAfterRemoval_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  words = ["jump","run","run","jump","run"], k = 2
        // Output: [3,4,4,3,4]
        String[] words = new String[]{"jump", "run", "run", "jump", "run"};
        int k = 2;
        int[] expected = new int[]{3, 4, 4, 3, 4};

        int[] actual = solution.longestCommonPrefix(words, k);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  words = ["dog","racer","car"], k = 2
        // Output: [0,0,0]
        String[] words = new String[]{"dog", "racer", "car"};
        int k = 2;
        int[] expected = new int[]{0, 0, 0};

        int[] actual = solution.longestCommonPrefix(words, k);

        assertArrayEquals(expected, actual);
    }
}
