package leetcode.two_pointers.lc_0696_count_binary_substrings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0696_CountBinarySubstrings_Approach2}.
 * Problem: Count Binary Substrings - https://leetcode.com/problems/count-binary-substrings/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0696_CountBinarySubstrings_Approach2Test {

    private final Solution0696_CountBinarySubstrings_Approach2 solution = new Solution0696_CountBinarySubstrings_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "00110011"
        // Output: 6
        String s = "00110011";
        int expected = 6;

        int actual = solution.countBinarySubstrings(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "10101"
        // Output: 4
        String s = "10101";
        int expected = 4;

        int actual = solution.countBinarySubstrings(s);

        assertEquals(expected, actual);
    }
}
