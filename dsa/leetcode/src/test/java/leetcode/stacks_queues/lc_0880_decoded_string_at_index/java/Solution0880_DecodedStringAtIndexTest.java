package leetcode.stacks_queues.lc_0880_decoded_string_at_index.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0880_DecodedStringAtIndex}.
 * Problem: Decoded String at Index - https://leetcode.com/problems/decoded-string-at-index/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0880_DecodedStringAtIndexTest {

    private final Solution0880_DecodedStringAtIndex solution = new Solution0880_DecodedStringAtIndex();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "leet2code3", k = 10
        // Output: "o"
        String s = "leet2code3";
        int k = 10;
        String expected = "o";

        String actual = solution.decodeAtIndex(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "ha22", k = 5
        // Output: "h"
        String s = "ha22";
        int k = 5;
        String expected = "h";

        String actual = solution.decodeAtIndex(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "a2345678999999999999999", k = 1
        // Output: "a"
        String s = "a2345678999999999999999";
        int k = 1;
        String expected = "a";

        String actual = solution.decodeAtIndex(s, k);

        assertEquals(expected, actual);
    }
}
