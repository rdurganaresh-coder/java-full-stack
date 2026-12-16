package leetcode.strings.lc_1758_minimum_changes_to_make_alternating_binary_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1758_MinimumChangesToMakeAlternatingBinaryString_Approach1}.
 * Problem: Minimum Changes To Make Alternating Binary String - https://leetcode.com/problems/minimum-changes-to-make-alternating-binary-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1758_MinimumChangesToMakeAlternatingBinaryString_Approach1Test {

    private final Solution1758_MinimumChangesToMakeAlternatingBinaryString_Approach1 solution = new Solution1758_MinimumChangesToMakeAlternatingBinaryString_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "0100"
        // Output: 1
        String s = "0100";
        int expected = 1;

        int actual = solution.minOperations(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "10"
        // Output: 0
        String s = "10";
        int expected = 0;

        int actual = solution.minOperations(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "1111"
        // Output: 2
        String s = "1111";
        int expected = 2;

        int actual = solution.minOperations(s);

        assertEquals(expected, actual);
    }
}
