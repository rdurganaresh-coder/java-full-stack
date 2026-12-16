package leetcode.math_bits.lc_1979_find_greatest_common_divisor_of_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1979_FindGreatestCommonDivisorOfArray_Approach3}.
 * Problem: Find Greatest Common Divisor of Array - https://leetcode.com/problems/find-greatest-common-divisor-of-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1979_FindGreatestCommonDivisorOfArray_Approach3Test {

    private final Solution1979_FindGreatestCommonDivisorOfArray_Approach3 solution = new Solution1979_FindGreatestCommonDivisorOfArray_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,5,6,9,10]
        // Output: 2
        int[] nums = new int[]{2, 5, 6, 9, 10};
        int expected = 2;

        int actual = solution.findGCD(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [7,5,6,8,3]
        // Output: 1
        int[] nums = new int[]{7, 5, 6, 8, 3};
        int expected = 1;

        int actual = solution.findGCD(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [3,3]
        // Output: 3
        int[] nums = new int[]{3, 3};
        int expected = 3;

        int actual = solution.findGCD(nums);

        assertEquals(expected, actual);
    }
}
