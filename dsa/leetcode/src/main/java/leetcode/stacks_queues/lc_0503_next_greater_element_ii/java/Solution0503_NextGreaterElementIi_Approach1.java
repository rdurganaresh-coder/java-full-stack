package leetcode.stacks_queues.lc_0503_next_greater_element_ii.java;

// Problem: Next Greater Element II
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/next-greater-element-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #503 - Next Greater Element II (Medium)
 *
 * Given a circular integer array nums (i.e., the next element of nums[nums.length - 1] is nums[0]), return
 * the next greater number for every element in nums.
 *
 * The next greater number of a number x is the first greater number to its traversing-order next in the
 * array, which means you could search circularly to find its next greater number. If it doesn't exist,
 * return -1 for this number.
 *
 * Example 1:
 *
 * Input: nums = [1,2,1]
 * Output: [2,-1,2]
 * Explanation: The first 1's next greater number is 2;
 * The number 2 can't find next greater number.
 * The second 1's next greater number needs to search circularly, which is also 2.
 *
 * Example 2:
 *
 * Input: nums = [1,2,3,4,3]
 * Output: [2,3,4,-1,4]
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^4
 *
 * - -10^9 <= nums[i] <= 10^9
 */
public class Solution0503_NextGreaterElementIi_Approach1 {

    public int[] nextGreaterElements(int[] nums) {
        int[] res = new int[nums.length];
        int[] doublenums = new int[nums.length * 2];
        System.arraycopy(nums, 0, doublenums, 0, nums.length);
        System.arraycopy(nums, 0, doublenums, nums.length, nums.length);
        for (int i = 0; i < nums.length; i++) {
            res[i]=-1;
            for (int j = i + 1; j < doublenums.length; j++) {
                if (doublenums[j] > doublenums[i]) {
                    res[i] = doublenums[j];
                    break;
                }
            }
        }
        return res;
    }
}
