package leetcode.math_bits.lc_0762_prime_number_of_set_bits_in_binary_representation.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0762_PrimeNumberOfSetBitsInBinaryRepresentation_Approach3}.
 * Problem: Prime Number of Set Bits in Binary Representation - https://leetcode.com/problems/prime-number-of-set-bits-in-binary-representation/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0762_PrimeNumberOfSetBitsInBinaryRepresentation_Approach3Test {

    private final Solution0762_PrimeNumberOfSetBitsInBinaryRepresentation_Approach3 solution = new Solution0762_PrimeNumberOfSetBitsInBinaryRepresentation_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  left = 6, right = 10
        // Output: 4
        int left = 6;
        int right = 10;
        int expected = 4;

        int actual = solution.countPrimeSetBits(left, right);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  left = 10, right = 15
        // Output: 5
        int left = 10;
        int right = 15;
        int expected = 5;

        int actual = solution.countPrimeSetBits(left, right);

        assertEquals(expected, actual);
    }
}
