package leetcode.two_pointers.lc_2461_maximum_sum_of_distinct_subarrays_with_length_k.java;

// Problem: Maximum Sum of Distinct Subarrays With Length K
// Approach 1/2: Official Editorial #1
// Source: https://leetcode.com/problems/maximum-sum-of-distinct-subarrays-with-length-k/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2461 - Maximum Sum of Distinct Subarrays With Length K (Medium)
 *
 * You are given an integer array nums and an integer k. Find the maximum subarray sum of all the subarrays
 * of nums that meet the following conditions:
 *
 * - The length of the subarray is k, and
 *
 * - All the elements of the subarray are distinct.
 *
 * Return the maximum subarray sum of all the subarrays that meet the conditions. If no subarray meets the
 * conditions, return 0.
 *
 * A subarray is a contiguous non-empty sequence of elements within an array.
 *
 * Example 1:
 *
 * Input: nums = [1,5,4,2,9,9,9], k = 3
 * Output: 15
 * Explanation: The subarrays of nums with length 3 are:
 * - [1,5,4] which meets the requirements and has a sum of 10.
 * - [5,4,2] which meets the requirements and has a sum of 11.
 * - [4,2,9] which meets the requirements and has a sum of 15.
 * - [2,9,9] which does not meet the requirements because the element 9 is repeated.
 * - [9,9,9] which does not meet the requirements because the element 9 is repeated.
 * We return 15 because it is the maximum subarray sum of all the subarrays that meet the conditions
 *
 * Example 2:
 *
 * Input: nums = [4,4,4], k = 3
 * Output: 0
 * Explanation: The subarrays of nums with length 3 are:
 * - [4,4,4] which does not meet the requirements because the element 4 is repeated.
 * We return 0 because no subarrays meet the conditions.
 *
 * Constraints:
 *
 * - 1 <= k <= nums.length <= 10^5
 *
 * - 1 <= nums[i] <= 10^5
 */
public class Solution2461_MaximumSumOfDistinctSubarraysWithLengthK_Approach1 {

    public long maximumSubarraySum(int[] nums, int k) {
        long ans = 0;
        long currentSum = 0;
        int begin = 0;
        int end = 0;

        HashMap<Integer, Integer> numToIndex = new HashMap<>();

        while (end < nums.length) {
            int currNum = nums[end];
            int lastOccurrence = numToIndex.getOrDefault(currNum, -1);
            // if current window already has number or if window is too big, adjust window
            while (begin <= lastOccurrence || end - begin + 1 > k) {
                currentSum -= nums[begin];
                begin++;
            }
            numToIndex.put(currNum, end);
            currentSum += nums[end];
            if (end - begin + 1 == k) {
                ans = Math.max(ans, currentSum);
            }
            end++;
        }
        return ans;
    }
}
