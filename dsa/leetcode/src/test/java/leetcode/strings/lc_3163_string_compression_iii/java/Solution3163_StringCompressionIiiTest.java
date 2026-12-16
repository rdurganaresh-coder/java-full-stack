package leetcode.strings.lc_3163_string_compression_iii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3163_StringCompressionIii}.
 * Problem: String Compression III - https://leetcode.com/problems/string-compression-iii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3163_StringCompressionIiiTest {

    private final Solution3163_StringCompressionIii solution = new Solution3163_StringCompressionIii();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  word = "abcde"
        // Output: "1a1b1c1d1e"
        String word = "abcde";
        String expected = "1a1b1c1d1e";

        String actual = solution.compressedString(word);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  word = "aaaaaaaaaaaaaabb"
        // Output: "9a5a2b"
        String word = "aaaaaaaaaaaaaabb";
        String expected = "9a5a2b";

        String actual = solution.compressedString(word);

        assertEquals(expected, actual);
    }
}
