package leetcode.math_bits.lc_1330_reverse_subarray_to_maximize_array_value.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1330_ReverseSubarrayToMaximizeArrayValue_Approach2}.
 * Problem: Reverse Subarray To Maximize Array Value - https://leetcode.com/problems/reverse-subarray-to-maximize-array-value/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1330_ReverseSubarrayToMaximizeArrayValue_Approach2Test {

    private final Solution1330_ReverseSubarrayToMaximizeArrayValue_Approach2 solution = new Solution1330_ReverseSubarrayToMaximizeArrayValue_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,3,1,5,4]
        // Output: 10
        int[] nums = new int[]{2, 3, 1, 5, 4};
        int expected = 10;

        int actual = solution.maxValueAfterReverse(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,4,9,24,2,1,10]
        // Output: 68
        int[] nums = new int[]{2, 4, 9, 24, 2, 1, 10};
        int expected = 68;

        int actual = solution.maxValueAfterReverse(nums);

        assertEquals(expected, actual);
    }
}
