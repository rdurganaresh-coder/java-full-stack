package leetcode.strings.lc_3545_minimum_deletions_for_at_most_k_distinct_characters.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach3}.
 * Problem: Minimum Deletions for At Most K Distinct Characters - https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach3Test {

    private final Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach3 solution = new Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abc", k = 2
        // Output: 1
        String s = "abc";
        int k = 2;
        int expected = 1;

        int actual = solution.minDeletion(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "aabb", k = 2
        // Output: 0
        String s = "aabb";
        int k = 2;
        int expected = 0;

        int actual = solution.minDeletion(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "yyyzz", k = 1
        // Output: 2
        String s = "yyyzz";
        int k = 1;
        int expected = 2;

        int actual = solution.minDeletion(s, k);

        assertEquals(expected, actual);
    }
}
