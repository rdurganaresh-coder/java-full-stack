package leetcode.math_bits.lc_1780_check_if_number_is_a_sum_of_powers_of_three.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1780_CheckIfNumberIsASumOfPowersOfThree_Approach3}.
 * Problem: Check if Number is a Sum of Powers of Three - https://leetcode.com/problems/check-if-number-is-a-sum-of-powers-of-three/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1780_CheckIfNumberIsASumOfPowersOfThree_Approach3Test {

    private final Solution1780_CheckIfNumberIsASumOfPowersOfThree_Approach3 solution = new Solution1780_CheckIfNumberIsASumOfPowersOfThree_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 12
        // Output: true
        int n = 12;
        boolean expected = true;

        boolean actual = solution.checkPowersOfThree(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 91
        // Output: true
        int n = 91;
        boolean expected = true;

        boolean actual = solution.checkPowersOfThree(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 21
        // Output: false
        int n = 21;
        boolean expected = false;

        boolean actual = solution.checkPowersOfThree(n);

        assertEquals(expected, actual);
    }
}
