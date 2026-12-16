package leetcode.math_bits.lc_3591_check_if_any_element_has_prime_frequency.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach1}.
 * Problem: Check if Any Element Has Prime Frequency - https://leetcode.com/problems/check-if-any-element-has-prime-frequency/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach1Test {

    private final Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach1 solution = new Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,4,5,4]
        // Output: true
        int[] nums = new int[]{1, 2, 3, 4, 5, 4};
        boolean expected = true;

        boolean actual = solution.checkPrimeFrequency(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3,4,5]
        // Output: false
        int[] nums = new int[]{1, 2, 3, 4, 5};
        boolean expected = false;

        boolean actual = solution.checkPrimeFrequency(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [2,2,2,4,4]
        // Output: true
        int[] nums = new int[]{2, 2, 2, 4, 4};
        boolean expected = true;

        boolean actual = solution.checkPrimeFrequency(nums);

        assertEquals(expected, actual);
    }
}
