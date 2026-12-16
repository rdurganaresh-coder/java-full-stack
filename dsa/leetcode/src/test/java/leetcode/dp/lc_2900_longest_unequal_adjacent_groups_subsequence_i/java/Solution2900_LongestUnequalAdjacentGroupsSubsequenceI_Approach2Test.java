package leetcode.dp.lc_2900_longest_unequal_adjacent_groups_subsequence_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2900_LongestUnequalAdjacentGroupsSubsequenceI_Approach2}.
 * Problem: Longest Unequal Adjacent Groups Subsequence I - https://leetcode.com/problems/longest-unequal-adjacent-groups-subsequence-i/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution2900_LongestUnequalAdjacentGroupsSubsequenceI_Approach2Test {

    private final Solution2900_LongestUnequalAdjacentGroupsSubsequenceI_Approach2 solution = new Solution2900_LongestUnequalAdjacentGroupsSubsequenceI_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  words = ["e","a","b"], groups = [0,0,1]
        // Output: ["e","b"]
        String[] words = new String[]{"e", "a", "b"};
        int[] groups = new int[]{0, 0, 1};
        List<String> expected = List.of("e", "b");

        List<String> actual = solution.getLongestSubsequence(words, groups);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  words = ["a","b","c","d"], groups = [1,0,1,1]
        // Output: ["a","b","c"]
        String[] words = new String[]{"a", "b", "c", "d"};
        int[] groups = new int[]{1, 0, 1, 1};
        List<String> expected = List.of("a", "b", "c");

        List<String> actual = solution.getLongestSubsequence(words, groups);

        assertEquals(expected, actual);
    }
}
