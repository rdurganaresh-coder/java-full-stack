package leetcode.dp.lc_1031_maximum_sum_of_two_non_overlapping_subarrays.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1031_MaximumSumOfTwoNonOverlappingSubarrays}.
 * Problem: Maximum Sum of Two Non-Overlapping Subarrays - https://leetcode.com/problems/maximum-sum-of-two-non-overlapping-subarrays/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1031_MaximumSumOfTwoNonOverlappingSubarraysTest {

    private final Solution1031_MaximumSumOfTwoNonOverlappingSubarrays solution = new Solution1031_MaximumSumOfTwoNonOverlappingSubarrays();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [0,6,5,2,2,5,1,9,4], firstLen = 1, secondLen = 2
        // Output: 20
        int[] nums = new int[]{0, 6, 5, 2, 2, 5, 1, 9, 4};
        int firstLen = 1;
        int secondLen = 2;
        int expected = 20;

        int actual = solution.maxSumTwoNoOverlap(nums, firstLen, secondLen);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [3,8,1,3,2,1,8,9,0], firstLen = 3, secondLen = 2
        // Output: 29
        int[] nums = new int[]{3, 8, 1, 3, 2, 1, 8, 9, 0};
        int firstLen = 3;
        int secondLen = 2;
        int expected = 29;

        int actual = solution.maxSumTwoNoOverlap(nums, firstLen, secondLen);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [2,1,5,6,0,9,5,0,3,8], firstLen = 4, secondLen = 3
        // Output: 31
        int[] nums = new int[]{2, 1, 5, 6, 0, 9, 5, 0, 3, 8};
        int firstLen = 4;
        int secondLen = 3;
        int expected = 31;

        int actual = solution.maxSumTwoNoOverlap(nums, firstLen, secondLen);

        assertEquals(expected, actual);
    }
}
