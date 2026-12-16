package leetcode.strings.lc_0761_special_binary_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0761_SpecialBinaryString_Approach1}.
 * Problem: Special Binary String - https://leetcode.com/problems/special-binary-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0761_SpecialBinaryString_Approach1Test {

    private final Solution0761_SpecialBinaryString_Approach1 solution = new Solution0761_SpecialBinaryString_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "11011000"
        // Output: "11100100"
        String s = "11011000";
        String expected = "11100100";

        String actual = solution.makeLargestSpecial(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "10"
        // Output: "10"
        String s = "10";
        String expected = "10";

        String actual = solution.makeLargestSpecial(s);

        assertEquals(expected, actual);
    }
}
