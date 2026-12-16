package leetcode.math_bits.lc_3226_number_of_bit_changes_to_make_two_integers_equal.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3226_NumberOfBitChangesToMakeTwoIntegersEqual}.
 * Problem: Number of Bit Changes to Make Two Integers Equal - https://leetcode.com/problems/number-of-bit-changes-to-make-two-integers-equal/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3226_NumberOfBitChangesToMakeTwoIntegersEqualTest {

    private final Solution3226_NumberOfBitChangesToMakeTwoIntegersEqual solution = new Solution3226_NumberOfBitChangesToMakeTwoIntegersEqual();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 13, k = 4
        // Output: 2
        int n = 13;
        int k = 4;
        int expected = 2;

        int actual = solution.minChanges(n, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 21, k = 21
        // Output: 0
        int n = 21;
        int k = 21;
        int expected = 0;

        int actual = solution.minChanges(n, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 14, k = 13
        // Output: -1
        int n = 14;
        int k = 13;
        int expected = -1;

        int actual = solution.minChanges(n, k);

        assertEquals(expected, actual);
    }
}
