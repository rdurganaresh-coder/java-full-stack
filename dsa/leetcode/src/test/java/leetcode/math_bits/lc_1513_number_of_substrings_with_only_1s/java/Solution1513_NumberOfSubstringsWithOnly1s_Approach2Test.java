package leetcode.math_bits.lc_1513_number_of_substrings_with_only_1s.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1513_NumberOfSubstringsWithOnly1s_Approach2}.
 * Problem: Number of Substrings With Only 1s - https://leetcode.com/problems/number-of-substrings-with-only-1s/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1513_NumberOfSubstringsWithOnly1s_Approach2Test {

    private final Solution1513_NumberOfSubstringsWithOnly1s_Approach2 solution = new Solution1513_NumberOfSubstringsWithOnly1s_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "0110111"
        // Output: 9
        String s = "0110111";
        int expected = 9;

        int actual = solution.numSub(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "101"
        // Output: 2
        String s = "101";
        int expected = 2;

        int actual = solution.numSub(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "111111"
        // Output: 21
        String s = "111111";
        int expected = 21;

        int actual = solution.numSub(s);

        assertEquals(expected, actual);
    }
}
