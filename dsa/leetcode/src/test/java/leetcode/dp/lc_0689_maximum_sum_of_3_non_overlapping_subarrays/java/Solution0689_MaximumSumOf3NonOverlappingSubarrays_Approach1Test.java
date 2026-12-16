package leetcode.dp.lc_0689_maximum_sum_of_3_non_overlapping_subarrays.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0689_MaximumSumOf3NonOverlappingSubarrays_Approach1}.
 * Problem: Maximum Sum of 3 Non-Overlapping Subarrays - https://leetcode.com/problems/maximum-sum-of-3-non-overlapping-subarrays/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution0689_MaximumSumOf3NonOverlappingSubarrays_Approach1Test {

    private final Solution0689_MaximumSumOf3NonOverlappingSubarrays_Approach1 solution = new Solution0689_MaximumSumOf3NonOverlappingSubarrays_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,1,2,6,7,5,1], k = 2
        // Output: [0,3,5]
        int[] nums = new int[]{1, 2, 1, 2, 6, 7, 5, 1};
        int k = 2;
        int[] expected = new int[]{0, 3, 5};

        int[] actual = solution.maxSumOfThreeSubarrays(nums, k);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,1,2,1,2,1,2,1], k = 2
        // Output: [0,2,4]
        int[] nums = new int[]{1, 2, 1, 2, 1, 2, 1, 2, 1};
        int k = 2;
        int[] expected = new int[]{0, 2, 4};

        int[] actual = solution.maxSumOfThreeSubarrays(nums, k);

        assertArrayEquals(expected, actual);
    }
}
