package leetcode.arrays.lc_1546_maximum_number_of_non_overlapping_subarrays_with_sum_equals_ta.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1546_MaximumNumberOfNonOverlappingSubarraysWithSumEqualsTarget_Approach2}.
 * Problem: Maximum Number of Non-Overlapping Subarrays With Sum Equals Target - https://leetcode.com/problems/maximum-number-of-non-overlapping-subarrays-with-sum-equals-target/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1546_MaximumNumberOfNonOverlappingSubarraysWithSumEqualsTarget_Approach2Test {

    private final Solution1546_MaximumNumberOfNonOverlappingSubarraysWithSumEqualsTarget_Approach2 solution = new Solution1546_MaximumNumberOfNonOverlappingSubarraysWithSumEqualsTarget_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,1,1,1,1], target = 2
        // Output: 2
        int[] nums = new int[]{1, 1, 1, 1, 1};
        int target = 2;
        int expected = 2;

        int actual = solution.maxNonOverlapping(nums, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [-1,3,5,1,4,2,-9], target = 6
        // Output: 2
        int[] nums = new int[]{-1, 3, 5, 1, 4, 2, -9};
        int target = 6;
        int expected = 2;

        int actual = solution.maxNonOverlapping(nums, target);

        assertEquals(expected, actual);
    }
}
