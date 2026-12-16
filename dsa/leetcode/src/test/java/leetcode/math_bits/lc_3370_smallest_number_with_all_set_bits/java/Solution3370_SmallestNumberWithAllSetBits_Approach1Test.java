package leetcode.math_bits.lc_3370_smallest_number_with_all_set_bits.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3370_SmallestNumberWithAllSetBits_Approach1}.
 * Problem: Smallest Number With All Set Bits - https://leetcode.com/problems/smallest-number-with-all-set-bits/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3370_SmallestNumberWithAllSetBits_Approach1Test {

    private final Solution3370_SmallestNumberWithAllSetBits_Approach1 solution = new Solution3370_SmallestNumberWithAllSetBits_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 5
        // Output: 7
        int n = 5;
        int expected = 7;

        int actual = solution.smallestNumber(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 10
        // Output: 15
        int n = 10;
        int expected = 15;

        int actual = solution.smallestNumber(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 3
        // Output: 3
        int n = 3;
        int expected = 3;

        int actual = solution.smallestNumber(n);

        assertEquals(expected, actual);
    }
}
