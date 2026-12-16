package leetcode.strings.lc_2325_decode_the_message.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2325_DecodeTheMessage}.
 * Problem: Decode the Message - https://leetcode.com/problems/decode-the-message/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2325_DecodeTheMessageTest {

    private final Solution2325_DecodeTheMessage solution = new Solution2325_DecodeTheMessage();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  key = "the quick brown fox jumps over the lazy dog", message = "vkbs bs t suepuv"
        // Output: "this is a secret"
        String key = "the quick brown fox jumps over the lazy dog";
        String message = "vkbs bs t suepuv";
        String expected = "this is a secret";

        String actual = solution.decodeMessage(key, message);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  key = "eljuxhpwnyrdgtqkviszcfmabo", message = "zwx hnfx lqantp mnoeius ycgk vcnjrdb"
        // Output: "the five boxing wizards jump quickly"
        String key = "eljuxhpwnyrdgtqkviszcfmabo";
        String message = "zwx hnfx lqantp mnoeius ycgk vcnjrdb";
        String expected = "the five boxing wizards jump quickly";

        String actual = solution.decodeMessage(key, message);

        assertEquals(expected, actual);
    }
}
