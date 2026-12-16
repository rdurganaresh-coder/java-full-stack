package leetcode.two_pointers.lc_0795_number_of_subarrays_with_bounded_maximum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0795_NumberOfSubarraysWithBoundedMaximum}.
 * Problem: Number of Subarrays with Bounded Maximum - https://leetcode.com/problems/number-of-subarrays-with-bounded-maximum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0795_NumberOfSubarraysWithBoundedMaximumTest {

    private final Solution0795_NumberOfSubarraysWithBoundedMaximum solution = new Solution0795_NumberOfSubarraysWithBoundedMaximum();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,1,4,3], left = 2, right = 3
        // Output: 3
        int[] nums = new int[]{2, 1, 4, 3};
        int left = 2;
        int right = 3;
        int expected = 3;

        int actual = solution.numSubarrayBoundedMax(nums, left, right);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,9,2,5,6], left = 2, right = 8
        // Output: 7
        int[] nums = new int[]{2, 9, 2, 5, 6};
        int left = 2;
        int right = 8;
        int expected = 7;

        int actual = solution.numSubarrayBoundedMax(nums, left, right);

        assertEquals(expected, actual);
    }
}
