package leetcode.strings.lc_3085_minimum_deletions_to_make_string_k_special.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach2}.
 * Problem: Minimum Deletions to Make String K-Special - https://leetcode.com/problems/minimum-deletions-to-make-string-k-special/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach2Test {

    private final Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach2 solution = new Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  word = "aabcaba", k = 0
        // Output: 3
        String word = "aabcaba";
        int k = 0;
        int expected = 3;

        int actual = solution.minimumDeletions(word, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  word = "dabdcbdcdcd", k = 2
        // Output: 2
        String word = "dabdcbdcdcd";
        int k = 2;
        int expected = 2;

        int actual = solution.minimumDeletions(word, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  word = "aaabaaa", k = 2
        // Output: 1
        String word = "aaabaaa";
        int k = 2;
        int expected = 1;

        int actual = solution.minimumDeletions(word, k);

        assertEquals(expected, actual);
    }
}
