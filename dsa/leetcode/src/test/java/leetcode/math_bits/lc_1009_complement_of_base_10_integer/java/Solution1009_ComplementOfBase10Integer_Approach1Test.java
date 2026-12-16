package leetcode.math_bits.lc_1009_complement_of_base_10_integer.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1009_ComplementOfBase10Integer_Approach1}.
 * Problem: Complement of Base 10 Integer - https://leetcode.com/problems/complement-of-base-10-integer/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1009_ComplementOfBase10Integer_Approach1Test {

    private final Solution1009_ComplementOfBase10Integer_Approach1 solution = new Solution1009_ComplementOfBase10Integer_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 5
        // Output: 2
        int n = 5;
        int expected = 2;

        int actual = solution.bitwiseComplement(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 7
        // Output: 0
        int n = 7;
        int expected = 0;

        int actual = solution.bitwiseComplement(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 10
        // Output: 5
        int n = 10;
        int expected = 5;

        int actual = solution.bitwiseComplement(n);

        assertEquals(expected, actual);
    }
}
