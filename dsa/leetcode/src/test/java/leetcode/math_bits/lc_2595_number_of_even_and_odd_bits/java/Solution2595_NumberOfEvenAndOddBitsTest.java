package leetcode.math_bits.lc_2595_number_of_even_and_odd_bits.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2595_NumberOfEvenAndOddBits}.
 * Problem: Number of Even and Odd Bits - https://leetcode.com/problems/number-of-even-and-odd-bits/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2595_NumberOfEvenAndOddBitsTest {

    private final Solution2595_NumberOfEvenAndOddBits solution = new Solution2595_NumberOfEvenAndOddBits();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 50
        // Output: [1,2]
        int n = 50;
        int[] expected = new int[]{1, 2};

        int[] actual = solution.evenOddBit(n);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 2
        // Output: [0,1]
        int n = 2;
        int[] expected = new int[]{0, 1};

        int[] actual = solution.evenOddBit(n);

        assertArrayEquals(expected, actual);
    }
}
