package leetcode.two_pointers.lc_1695_maximum_erasure_value.java;

// Problem: Maximum Erasure Value
// Approach 1/3: Maximum Erasure Value || Beats 100% 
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
public class Solution1695_MaximumErasureValue_Approach1 {
    public int maximumUniqueSubarray(int[] nums) {
        int result = 0, currentSum = 0, start = 0;
        Set<Integer> seen = new HashSet<>();

        for (int end = 0; end < nums.length; end++) {

            while (seen.contains(nums[end])) {
                seen.remove(nums[start]);
                currentSum -= nums[start];
                start++;
            }

            currentSum += nums[end];
            seen.add(nums[end]);

            result = Math.max(result, currentSum);
        }

        return result;
    }
}
