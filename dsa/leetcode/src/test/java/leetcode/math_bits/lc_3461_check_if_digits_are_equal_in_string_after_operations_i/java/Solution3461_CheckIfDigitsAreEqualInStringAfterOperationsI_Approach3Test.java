package leetcode.math_bits.lc_3461_check_if_digits_are_equal_in_string_after_operations_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3461_CheckIfDigitsAreEqualInStringAfterOperationsI_Approach3}.
 * Problem: Check If Digits Are Equal in String After Operations I - https://leetcode.com/problems/check-if-digits-are-equal-in-string-after-operations-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3461_CheckIfDigitsAreEqualInStringAfterOperationsI_Approach3Test {

    private final Solution3461_CheckIfDigitsAreEqualInStringAfterOperationsI_Approach3 solution = new Solution3461_CheckIfDigitsAreEqualInStringAfterOperationsI_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "3902"
        // Output: true
        String s = "3902";
        boolean expected = true;

        boolean actual = solution.hasSameDigits(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "34789"
        // Output: false
        String s = "34789";
        boolean expected = false;

        boolean actual = solution.hasSameDigits(s);

        assertEquals(expected, actual);
    }
}
