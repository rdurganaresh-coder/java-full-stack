package leetcode.strings.lc_0006_zigzag_conversion.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0006_ZigzagConversion_Approach2}.
 * Problem: Zigzag Conversion - https://leetcode.com/problems/zigzag-conversion/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0006_ZigzagConversion_Approach2Test {

    private final Solution0006_ZigzagConversion_Approach2 solution = new Solution0006_ZigzagConversion_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "PAYPALISHIRING", numRows = 3
        // Output: "PAHNAPLSIIGYIR"
        String s = "PAYPALISHIRING";
        int numRows = 3;
        String expected = "PAHNAPLSIIGYIR";

        String actual = solution.convert(s, numRows);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "PAYPALISHIRING", numRows = 4
        // Output: "PINALSIGYAHRPI"
        String s = "PAYPALISHIRING";
        int numRows = 4;
        String expected = "PINALSIGYAHRPI";

        String actual = solution.convert(s, numRows);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "A", numRows = 1
        // Output: "A"
        String s = "A";
        int numRows = 1;
        String expected = "A";

        String actual = solution.convert(s, numRows);

        assertEquals(expected, actual);
    }
}
