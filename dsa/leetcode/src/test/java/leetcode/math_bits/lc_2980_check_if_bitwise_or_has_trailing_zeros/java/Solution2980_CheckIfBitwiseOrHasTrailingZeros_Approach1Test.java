package leetcode.math_bits.lc_2980_check_if_bitwise_or_has_trailing_zeros.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2980_CheckIfBitwiseOrHasTrailingZeros_Approach1}.
 * Problem: Check if Bitwise OR Has Trailing Zeros - https://leetcode.com/problems/check-if-bitwise-or-has-trailing-zeros/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2980_CheckIfBitwiseOrHasTrailingZeros_Approach1Test {

    private final Solution2980_CheckIfBitwiseOrHasTrailingZeros_Approach1 solution = new Solution2980_CheckIfBitwiseOrHasTrailingZeros_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,4,5]
        // Output: true
        int[] nums = new int[]{1, 2, 3, 4, 5};
        boolean expected = true;

        boolean actual = solution.hasTrailingZeros(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,4,8,16]
        // Output: true
        int[] nums = new int[]{2, 4, 8, 16};
        boolean expected = true;

        boolean actual = solution.hasTrailingZeros(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,3,5,7,9]
        // Output: false
        int[] nums = new int[]{1, 3, 5, 7, 9};
        boolean expected = false;

        boolean actual = solution.hasTrailingZeros(nums);

        assertEquals(expected, actual);
    }
}
