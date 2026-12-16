package leetcode.dp.lc_0091_decode_ways.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0091_DecodeWays_Approach1}.
 * Problem: Decode Ways - https://leetcode.com/problems/decode-ways/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution0091_DecodeWays_Approach1Test {

    private final Solution0091_DecodeWays_Approach1 solution = new Solution0091_DecodeWays_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "12"
        // Output: 2
        String s = "12";
        int expected = 2;

        int actual = solution.numDecodings(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "226"
        // Output: 3
        String s = "226";
        int expected = 3;

        int actual = solution.numDecodings(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "06"
        // Output: 0
        String s = "06";
        int expected = 0;

        int actual = solution.numDecodings(s);

        assertEquals(expected, actual);
    }
}
