package leetcode.arrays.lc_0525_contiguous_array.java;

// Problem: Contiguous Array
// Approach 3/3: NeetCode Optimal Java
// Source: https://leetcode.com/problems/contiguous-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #525 - Contiguous Array (Medium)
 *
 * Given a binary array nums, return the maximum length of a contiguous subarray with an equal number of 0 and 1.
 *
 * Example 1:
 *
 * Input: nums = [0,1]
 * Output: 2
 * Explanation: [0, 1] is the longest contiguous subarray with an equal number of 0 and 1.
 *
 * Example 2:
 *
 * Input: nums = [0,1,0]
 * Output: 2
 * Explanation: [0, 1] (or [1, 0]) is a longest contiguous subarray with equal number of 0 and 1.
 *
 * Example 3:
 *
 * Input: nums = [0,1,1,1,1,1,0,0,0]
 * Output: 6
 * Explanation: [1,1,1,0,0,0] is the longest contiguous subarray with equal number of 0 and 1.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - nums[i] is either 0 or 1.
 */
public class Solution0525_ContiguousArray_Approach3 {
    public int findMaxLength(int[] nums) {
        int zero = 0;
        int one = 0;
        int res = 0;

        HashMap<Integer, Integer> diffIndex = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int n = nums[i];
            if (n == 0)
                zero++;
            else
                one++;
            if (diffIndex.get(one - zero) == null)
                diffIndex.put(one - zero, i);

            if (one == zero) {
                res = one + zero;
            } else {
                int idx = diffIndex.getOrDefault(one - zero, 0);
                res = Math.max(res, i - idx);
            }
        }

        return res;
    }
}
