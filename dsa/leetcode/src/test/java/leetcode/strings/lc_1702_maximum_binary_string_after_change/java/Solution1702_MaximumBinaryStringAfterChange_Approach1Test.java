package leetcode.strings.lc_1702_maximum_binary_string_after_change.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1702_MaximumBinaryStringAfterChange_Approach1}.
 * Problem: Maximum Binary String After Change - https://leetcode.com/problems/maximum-binary-string-after-change/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1702_MaximumBinaryStringAfterChange_Approach1Test {

    private final Solution1702_MaximumBinaryStringAfterChange_Approach1 solution = new Solution1702_MaximumBinaryStringAfterChange_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  binary = "000110"
        // Output: "111011"
        String binary = "000110";
        String expected = "111011";

        String actual = solution.maximumBinaryString(binary);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  binary = "01"
        // Output: "01"
        String binary = "01";
        String expected = "01";

        String actual = solution.maximumBinaryString(binary);

        assertEquals(expected, actual);
    }
}
