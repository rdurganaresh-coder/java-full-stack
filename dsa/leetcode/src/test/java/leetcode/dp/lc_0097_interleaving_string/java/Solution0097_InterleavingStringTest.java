package leetcode.dp.lc_0097_interleaving_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0097_InterleavingString}.
 * Problem: Interleaving String - https://leetcode.com/problems/interleaving-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0097_InterleavingStringTest {

    private final Solution0097_InterleavingString solution = new Solution0097_InterleavingString();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s1 = "aabcc", s2 = "dbbca", s3 = "aadbbcbcac"
        // Output: true
        String s1 = "aabcc";
        String s2 = "dbbca";
        String s3 = "aadbbcbcac";
        boolean expected = true;

        boolean actual = solution.isInterleave(s1, s2, s3);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s1 = "aabcc", s2 = "dbbca", s3 = "aadbbbaccc"
        // Output: false
        String s1 = "aabcc";
        String s2 = "dbbca";
        String s3 = "aadbbbaccc";
        boolean expected = false;

        boolean actual = solution.isInterleave(s1, s2, s3);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s1 = "", s2 = "", s3 = ""
        // Output: true
        String s1 = "";
        String s2 = "";
        String s3 = "";
        boolean expected = true;

        boolean actual = solution.isInterleave(s1, s2, s3);

        assertEquals(expected, actual);
    }
}
