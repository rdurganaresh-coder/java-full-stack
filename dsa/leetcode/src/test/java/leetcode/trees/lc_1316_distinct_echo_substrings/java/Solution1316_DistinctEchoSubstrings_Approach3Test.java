package leetcode.trees.lc_1316_distinct_echo_substrings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1316_DistinctEchoSubstrings_Approach3}.
 * Problem: Distinct Echo Substrings - https://leetcode.com/problems/distinct-echo-substrings/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1316_DistinctEchoSubstrings_Approach3Test {

    private final Solution1316_DistinctEchoSubstrings_Approach3 solution = new Solution1316_DistinctEchoSubstrings_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  text = "abcabcabc"
        // Output: 3
        String text = "abcabcabc";
        int expected = 3;

        int actual = solution.distinctEchoSubstrings(text);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  text = "leetcodeleetcode"
        // Output: 2
        String text = "leetcodeleetcode";
        int expected = 2;

        int actual = solution.distinctEchoSubstrings(text);

        assertEquals(expected, actual);
    }
}
