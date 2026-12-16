package leetcode.dp.lc_0639_decode_ways_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0639_DecodeWaysIi_Approach1}.
 * Problem: Decode Ways II - https://leetcode.com/problems/decode-ways-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0639_DecodeWaysIi_Approach1Test {

    private final Solution0639_DecodeWaysIi_Approach1 solution = new Solution0639_DecodeWaysIi_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "*"
        // Output: 9
        String s = "*";
        int expected = 9;

        int actual = solution.numDecodings(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "1*"
        // Output: 18
        String s = "1*";
        int expected = 18;

        int actual = solution.numDecodings(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "2*"
        // Output: 15
        String s = "2*";
        int expected = 15;

        int actual = solution.numDecodings(s);

        assertEquals(expected, actual);
    }
}
