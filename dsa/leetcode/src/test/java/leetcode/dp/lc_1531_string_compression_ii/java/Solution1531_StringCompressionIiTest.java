package leetcode.dp.lc_1531_string_compression_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1531_StringCompressionIi}.
 * Problem: String Compression II - https://leetcode.com/problems/string-compression-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1531_StringCompressionIiTest {

    private final Solution1531_StringCompressionIi solution = new Solution1531_StringCompressionIi();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "aaabcccd", k = 2
        // Output: 4
        String s = "aaabcccd";
        int k = 2;
        int expected = 4;

        int actual = solution.getLengthOfOptimalCompression(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "aabbaa", k = 2
        // Output: 2
        String s = "aabbaa";
        int k = 2;
        int expected = 2;

        int actual = solution.getLengthOfOptimalCompression(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "aaaaaaaaaaa", k = 0
        // Output: 3
        String s = "aaaaaaaaaaa";
        int k = 0;
        int expected = 3;

        int actual = solution.getLengthOfOptimalCompression(s, k);

        assertEquals(expected, actual);
    }
}
