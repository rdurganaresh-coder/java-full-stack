package leetcode.two_pointers.lc_0443_string_compression.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0443_StringCompression}.
 * Problem: String Compression - https://leetcode.com/problems/string-compression/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0443_StringCompressionTest {

    private final Solution0443_StringCompression solution = new Solution0443_StringCompression();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  chars = ["a","a","b","b","c","c","c"]
        // Output: 6
        char[] chars = new char[]{'a', 'a', 'b', 'b', 'c', 'c', 'c'};
        int expected = 6;

        int actual = solution.compress(chars);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  chars = ["a"]
        // Output: 1
        char[] chars = new char[]{'a'};
        int expected = 1;

        int actual = solution.compress(chars);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  chars = ["a","b","b","b","b","b","b","b","b","b","b","b","b"]
        // Output: 4
        char[] chars = new char[]{'a', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b'};
        int expected = 4;

        int actual = solution.compress(chars);

        assertEquals(expected, actual);
    }
}
