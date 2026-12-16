package leetcode.arrays.lc_3392_count_subarrays_of_length_three_with_a_condition.java;

// Problem: Count Subarrays of Length Three With a Condition
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/count-subarrays-of-length-three-with-a-condition/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3392 - Count Subarrays of Length Three With a Condition (Easy)
 *
 * Given an integer array nums, return the number of subarrays of length 3 such that the sum of the first
 * and third numbers equals exactly half of the second number.
 *
 * Example 1:
 *
 * Input: nums = [1,2,1,4,1]
 *
 * Output: 1
 *
 * Explanation:
 *
 * Only the subarray [1,4,1] contains exactly 3 elements where the sum of the first and third numbers equals
 * half the middle number.
 *
 * Example 2:
 *
 * Input: nums = [1,1,1]
 *
 * Output: 0
 *
 * Explanation:
 *
 * [1,1,1] is the only subarray of length 3. However, its first and third numbers do not add to half the
 * middle number.
 *
 * Constraints:
 *
 * - 3 <= nums.length <= 100
 *
 * - -100 <= nums[i] <= 100
 */
public class Solution3392_CountSubarraysOfLengthThreeWithACondition_Approach1 {

    public int countSubarrays(int[] nums) {
        int n = nums.length;
        int ans = 0;
        for (int i = 1; i < n - 1; ++i) {
            if (nums[i] == (nums[i - 1] + nums[i + 1]) * 2) {
                ++ans;
            }
        }
        return ans;
    }
}
