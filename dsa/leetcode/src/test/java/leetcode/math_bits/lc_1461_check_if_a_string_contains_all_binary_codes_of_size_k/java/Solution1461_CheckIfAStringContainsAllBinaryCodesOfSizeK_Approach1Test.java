package leetcode.math_bits.lc_1461_check_if_a_string_contains_all_binary_codes_of_size_k.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1461_CheckIfAStringContainsAllBinaryCodesOfSizeK_Approach1}.
 * Problem: Check If a String Contains All Binary Codes of Size K - https://leetcode.com/problems/check-if-a-string-contains-all-binary-codes-of-size-k/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1461_CheckIfAStringContainsAllBinaryCodesOfSizeK_Approach1Test {

    private final Solution1461_CheckIfAStringContainsAllBinaryCodesOfSizeK_Approach1 solution = new Solution1461_CheckIfAStringContainsAllBinaryCodesOfSizeK_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "00110110", k = 2
        // Output: true
        String s = "00110110";
        int k = 2;
        boolean expected = true;

        boolean actual = solution.hasAllCodes(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "0110", k = 1
        // Output: true
        String s = "0110";
        int k = 1;
        boolean expected = true;

        boolean actual = solution.hasAllCodes(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "0110", k = 2
        // Output: false
        String s = "0110";
        int k = 2;
        boolean expected = false;

        boolean actual = solution.hasAllCodes(s, k);

        assertEquals(expected, actual);
    }
}
