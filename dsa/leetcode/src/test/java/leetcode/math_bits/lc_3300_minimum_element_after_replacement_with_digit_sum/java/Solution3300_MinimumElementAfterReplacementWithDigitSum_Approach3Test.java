package leetcode.math_bits.lc_3300_minimum_element_after_replacement_with_digit_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach3}.
 * Problem: Minimum Element After Replacement With Digit Sum - https://leetcode.com/problems/minimum-element-after-replacement-with-digit-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach3Test {

    private final Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach3 solution = new Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [10,12,13,14]
        // Output: 1
        int[] nums = new int[]{10, 12, 13, 14};
        int expected = 1;

        int actual = solution.minElement(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3,4]
        // Output: 1
        int[] nums = new int[]{1, 2, 3, 4};
        int expected = 1;

        int actual = solution.minElement(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [999,19,199]
        // Output: 10
        int[] nums = new int[]{999, 19, 199};
        int expected = 10;

        int actual = solution.minElement(nums);

        assertEquals(expected, actual);
    }
}
