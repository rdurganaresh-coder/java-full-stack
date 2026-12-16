package leetcode.dp.lc_2901_longest_unequal_adjacent_groups_subsequence_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2901_LongestUnequalAdjacentGroupsSubsequenceIi_Approach2}.
 * Problem: Longest Unequal Adjacent Groups Subsequence II - https://leetcode.com/problems/longest-unequal-adjacent-groups-subsequence-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution2901_LongestUnequalAdjacentGroupsSubsequenceIi_Approach2Test {

    private final Solution2901_LongestUnequalAdjacentGroupsSubsequenceIi_Approach2 solution = new Solution2901_LongestUnequalAdjacentGroupsSubsequenceIi_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  words = ["bab","dab","cab"], groups = [1,2,2]
        // Output: ["bab","cab"]
        String[] words = new String[]{"bab", "dab", "cab"};
        int[] groups = new int[]{1, 2, 2};
        List<String> expected = List.of("bab", "cab");

        List<String> actual = solution.getWordsInLongestSubsequence(words, groups);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  words = ["a","b","c","d"], groups = [1,2,3,4]
        // Output: ["a","b","c","d"]
        String[] words = new String[]{"a", "b", "c", "d"};
        int[] groups = new int[]{1, 2, 3, 4};
        List<String> expected = List.of("a", "b", "c", "d");

        List<String> actual = solution.getWordsInLongestSubsequence(words, groups);

        assertEquals(expected, actual);
    }
}
