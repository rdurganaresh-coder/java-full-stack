package leetcode.math_bits.lc_0191_number_of_1_bits.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0191_NumberOf1Bits_Approach2}.
 * Problem: Number of 1 Bits - https://leetcode.com/problems/number-of-1-bits/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0191_NumberOf1Bits_Approach2Test {

    private final Solution0191_NumberOf1Bits_Approach2 solution = new Solution0191_NumberOf1Bits_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 11
        // Output: 3
        int n = 11;
        int expected = 3;

        int actual = solution.hammingWeight(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 128
        // Output: 1
        int n = 128;
        int expected = 1;

        int actual = solution.hammingWeight(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 2147483645
        // Output: 30
        int n = 2147483645;
        int expected = 30;

        int actual = solution.hammingWeight(n);

        assertEquals(expected, actual);
    }
}
