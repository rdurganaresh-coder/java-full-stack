package leetcode.math_bits.lc_1685_sum_of_absolute_differences_in_a_sorted_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1685_SumOfAbsoluteDifferencesInASortedArray_Approach2}.
 * Problem: Sum of Absolute Differences in a Sorted Array - https://leetcode.com/problems/sum-of-absolute-differences-in-a-sorted-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1685_SumOfAbsoluteDifferencesInASortedArray_Approach2Test {

    private final Solution1685_SumOfAbsoluteDifferencesInASortedArray_Approach2 solution = new Solution1685_SumOfAbsoluteDifferencesInASortedArray_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,3,5]
        // Output: [4,3,5]
        int[] nums = new int[]{2, 3, 5};
        int[] expected = new int[]{4, 3, 5};

        int[] actual = solution.getSumAbsoluteDifferences(nums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,4,6,8,10]
        // Output: [24,15,13,15,21]
        int[] nums = new int[]{1, 4, 6, 8, 10};
        int[] expected = new int[]{24, 15, 13, 15, 21};

        int[] actual = solution.getSumAbsoluteDifferences(nums);

        assertArrayEquals(expected, actual);
    }
}
