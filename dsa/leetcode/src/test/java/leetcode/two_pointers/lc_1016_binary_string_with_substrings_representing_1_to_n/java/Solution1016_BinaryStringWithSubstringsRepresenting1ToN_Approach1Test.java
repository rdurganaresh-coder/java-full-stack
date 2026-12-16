package leetcode.two_pointers.lc_1016_binary_string_with_substrings_representing_1_to_n.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1016_BinaryStringWithSubstringsRepresenting1ToN_Approach1}.
 * Problem: Binary String With Substrings Representing 1 To N - https://leetcode.com/problems/binary-string-with-substrings-representing-1-to-n/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1016_BinaryStringWithSubstringsRepresenting1ToN_Approach1Test {

    private final Solution1016_BinaryStringWithSubstringsRepresenting1ToN_Approach1 solution = new Solution1016_BinaryStringWithSubstringsRepresenting1ToN_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "0110", n = 3
        // Output: true
        String s = "0110";
        int n = 3;
        boolean expected = true;

        boolean actual = solution.queryString(s, n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "0110", n = 4
        // Output: false
        String s = "0110";
        int n = 4;
        boolean expected = false;

        boolean actual = solution.queryString(s, n);

        assertEquals(expected, actual);
    }
}
