package leetcode.two_pointers.lc_0541_reverse_string_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0541_ReverseStringIi_Approach1}.
 * Problem: Reverse String II - https://leetcode.com/problems/reverse-string-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0541_ReverseStringIi_Approach1Test {

    private final Solution0541_ReverseStringIi_Approach1 solution = new Solution0541_ReverseStringIi_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abcdefg", k = 2
        // Output: "bacdfeg"
        String s = "abcdefg";
        int k = 2;
        String expected = "bacdfeg";

        String actual = solution.reverseStr(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abcd", k = 2
        // Output: "bacd"
        String s = "abcd";
        int k = 2;
        String expected = "bacd";

        String actual = solution.reverseStr(s, k);

        assertEquals(expected, actual);
    }
}
