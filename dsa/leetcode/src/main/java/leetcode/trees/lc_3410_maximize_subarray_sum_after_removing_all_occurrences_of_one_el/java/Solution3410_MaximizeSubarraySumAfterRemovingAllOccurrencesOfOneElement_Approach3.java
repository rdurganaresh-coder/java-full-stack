package leetcode.trees.lc_3410_maximize_subarray_sum_after_removing_all_occurrences_of_one_el.java;

// Problem: Maximize Subarray Sum After Removing All Occurrences of One Element
// Approach 3/3: 3410. Maximize Subarray Sum After Removing All Occurrences of One Element
// Source: https://leetcode.com/problems/maximize-subarray-sum-after-removing-all-occurrences-of-one-element/

import java.util.*;

import java.util.HashMap;
import java.util.Map;

/**
 * [PROBLEM STATEMENT]
 * #3410 - Maximize Subarray Sum After Removing All Occurrences of One Element (Hard)
 *
 * You are given an integer array nums.
 *
 * You can do the following operation on the array at most once:
 *
 * - Choose any integer x such that nums remains non-empty on removing all occurrences of x.
 *
 * - Remove all occurrences of x from the array.
 *
 * Return the maximum subarray sum across all possible resulting arrays.
 *
 * Example 1:
 *
 * Input: nums = [-3,2,-2,-1,3,-2,3]
 *
 * Output: 7
 *
 * Explanation:
 *
 * We can have the following arrays after at most one operation:
 *
 * - The original array is nums = [-3, 2, -2, -1, 3, -2, 3]. The maximum subarray sum is 3 + (-2) + 3 = 4.
 *
 * - Deleting all occurences of x = -3 results in nums = [2, -2, -1, 3, -2, 3]. The maximum subarray sum is
 * 3 + (-2) + 3 = 4.
 *
 * - Deleting all occurences of x = -2 results in nums = [-3, 2, -1, 3, 3]. The maximum subarray sum is 2 +
 * (-1) + 3 + 3 = 7.
 *
 * - Deleting all occurences of x = -1 results in nums = [-3, 2, -2, 3, -2, 3]. The maximum subarray sum is
 * 3 + (-2) + 3 = 4.
 *
 * - Deleting all occurences of x = 3 results in nums = [-3, 2, -2, -1, -2]. The maximum subarray sum is 2.
 *
 * The output is max(4, 4, 7, 4, 2) = 7.
 *
 * Example 2:
 *
 * Input: nums = [1,2,3,4]
 *
 * Output: 10
 *
 * Explanation:
 *
 * It is optimal to not perform any operations.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - -10^6 <= nums[i] <= 10^6
 */
public class Solution3410_MaximizeSubarraySumAfterRemovingAllOccurrencesOfOneElement_Approach3 {
    public long maxSubarraySum(int[] nums) {
        Map<Integer, Long> map = new HashMap<>();
        map.put(0, 0L);

        long result = Long.MIN_VALUE;
        long prefixSum = 0;
        long lowest = 0;
        for (int num : nums) {
            prefixSum += num;
            result = Math.max(result, prefixSum - lowest);
            if (num < 0) {
                map.put(num, num + Math.min(map.getOrDefault(num, 0L), map.get(0)));
                lowest = Math.min(lowest, map.get(num));
            }
            long negativePrefixSum = map.get(0);
            map.put(0, Math.min(negativePrefixSum, prefixSum));
            lowest = Math.min(lowest, negativePrefixSum);
        }
        return result;
    }
}
