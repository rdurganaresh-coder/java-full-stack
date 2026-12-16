package leetcode.dp.lc_0940_distinct_subsequences_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0940_DistinctSubsequencesIi_Approach1}.
 * Problem: Distinct Subsequences II - https://leetcode.com/problems/distinct-subsequences-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0940_DistinctSubsequencesIi_Approach1Test {

    private final Solution0940_DistinctSubsequencesIi_Approach1 solution = new Solution0940_DistinctSubsequencesIi_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abc"
        // Output: 7
        String S = "abc";
        int expected = 7;

        int actual = solution.distinctSubseqII(S);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "aba"
        // Output: 6
        String S = "aba";
        int expected = 6;

        int actual = solution.distinctSubseqII(S);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "aaa"
        // Output: 3
        String S = "aaa";
        int expected = 3;

        int actual = solution.distinctSubseqII(S);

        assertEquals(expected, actual);
    }
}
