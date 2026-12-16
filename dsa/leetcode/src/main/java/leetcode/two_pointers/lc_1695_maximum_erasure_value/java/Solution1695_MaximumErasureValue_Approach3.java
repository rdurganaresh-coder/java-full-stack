package leetcode.two_pointers.lc_1695_maximum_erasure_value.java;

// Problem: Maximum Erasure Value
// Approach 3/3: Sliding Technique Revision, diagram Dry Run how window Grow & Shrink, No GPT || Easy To Understand
// Source: https://leetcode.com/problems/maximum-erasure-value/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1695 - Maximum Erasure Value (Medium)
 *
 * You are given an array of positive integers nums and want to erase a subarray containing unique elements.
 * The score you get by erasing the subarray is equal to the sum of its elements.
 *
 * Return the maximum score you can get by erasing exactly one subarray.
 *
 * An array b is called to be a subarray of a if it forms a contiguous subsequence of a, that is, if it is
 * equal to a[l],a[l+1],...,a[r] for some (l,r).
 *
 * Example 1:
 *
 * Input: nums = [4,2,4,5,6]
 * Output: 17
 * Explanation: The optimal subarray here is [2,4,5,6].
 *
 * Example 2:
 *
 * Input: nums = [5,2,1,2,5,2,1,2,5]
 * Output: 8
 * Explanation: The optimal subarray here is [5,2,1] or [1,2,5].
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - 1 <= nums[i] <= 10^4
 */
public class Solution1695_MaximumErasureValue_Approach3 {
    public int maximumUniqueSubarray(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        int l = 0, r = 0;
        int sum = 0, max = 0;

        while (r < nums.length) {
            if (map.containsKey(nums[r]) && map.get(nums[r]) > 0) {
                while (map.get(nums[r]) > 0) {
                    map.put(nums[l], map.get(nums[l]) - 1);
                    sum -= nums[l];
                    l++;
                }
            }

            map.put(nums[r], map.getOrDefault(nums[r], 0) + 1);
            sum += nums[r];
            max = Math.max(max, sum);
            r++;
        }

        return max;
    }
}
