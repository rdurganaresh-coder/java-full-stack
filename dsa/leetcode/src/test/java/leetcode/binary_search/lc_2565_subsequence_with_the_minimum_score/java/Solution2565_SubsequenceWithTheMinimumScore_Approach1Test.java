package leetcode.binary_search.lc_2565_subsequence_with_the_minimum_score.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2565_SubsequenceWithTheMinimumScore_Approach1}.
 * Problem: Subsequence With the Minimum Score - https://leetcode.com/problems/subsequence-with-the-minimum-score/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2565_SubsequenceWithTheMinimumScore_Approach1Test {

    private final Solution2565_SubsequenceWithTheMinimumScore_Approach1 solution = new Solution2565_SubsequenceWithTheMinimumScore_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abacaba", t = "bzaa"
        // Output: 1
        String s = "abacaba";
        String t = "bzaa";
        int expected = 1;

        int actual = solution.minimumScore(s, t);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "cde", t = "xyz"
        // Output: 3
        String s = "cde";
        String t = "xyz";
        int expected = 3;

        int actual = solution.minimumScore(s, t);

        assertEquals(expected, actual);
    }
}
