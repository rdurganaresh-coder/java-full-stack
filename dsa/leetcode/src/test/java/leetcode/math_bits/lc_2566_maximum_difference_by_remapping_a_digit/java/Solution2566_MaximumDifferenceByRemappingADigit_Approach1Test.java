package leetcode.math_bits.lc_2566_maximum_difference_by_remapping_a_digit.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2566_MaximumDifferenceByRemappingADigit_Approach1}.
 * Problem: Maximum Difference by Remapping a Digit - https://leetcode.com/problems/maximum-difference-by-remapping-a-digit/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2566_MaximumDifferenceByRemappingADigit_Approach1Test {

    private final Solution2566_MaximumDifferenceByRemappingADigit_Approach1 solution = new Solution2566_MaximumDifferenceByRemappingADigit_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num = 11891
        // Output: 99009
        int num = 11891;
        int expected = 99009;

        int actual = solution.minMaxDifference(num);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num = 90
        // Output: 99
        int num = 90;
        int expected = 99;

        int actual = solution.minMaxDifference(num);

        assertEquals(expected, actual);
    }
}
