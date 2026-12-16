package leetcode.stacks_queues.lc_0394_decode_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0394_DecodeString_Approach2}.
 * Problem: Decode String - https://leetcode.com/problems/decode-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0394_DecodeString_Approach2Test {

    private final Solution0394_DecodeString_Approach2 solution = new Solution0394_DecodeString_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "3[a]2[bc]"
        // Output: "aaabcbc"
        String s = "3[a]2[bc]";
        String expected = "aaabcbc";

        String actual = solution.decodeString(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "3[a2[c]]"
        // Output: "accaccacc"
        String s = "3[a2[c]]";
        String expected = "accaccacc";

        String actual = solution.decodeString(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "2[abc]3[cd]ef"
        // Output: "abcabccdcdcdef"
        String s = "2[abc]3[cd]ef";
        String expected = "abcabccdcdcdef";

        String actual = solution.decodeString(s);

        assertEquals(expected, actual);
    }
}
