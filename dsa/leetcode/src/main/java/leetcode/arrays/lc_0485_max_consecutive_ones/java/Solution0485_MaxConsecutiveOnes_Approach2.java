package leetcode.arrays.lc_0485_max_consecutive_ones.java;

// Problem: Max Consecutive Ones
// Approach 2/3: 【Video】Simple counting and Sliding Window - 2 solutions
// Source: https://leetcode.com/problems/max-consecutive-ones/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #485 - Max Consecutive Ones (Easy)
 *
 * Given a binary array nums, return the maximum number of consecutive 1's in the array.
 *
 * Example 1:
 *
 * Input: nums = [1,1,0,1,1,1]
 * Output: 3
 * Explanation: The first two digits or the last three digits are consecutive 1s. The maximum number of
 * consecutive 1s is 3.
 *
 * Example 2:
 *
 * Input: nums = [1,0,1,1,0,1]
 * Output: 2
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - nums[i] is either 0 or 1.
 */
public class Solution0485_MaxConsecutiveOnes_Approach2 {
    public int findMaxConsecutiveOnes(int[] nums) {
        int res = 0;
        int count = 0;

        for (int n : nums) {
            if (n == 0) {
                count = 0;
            } else {
                count++;
            }

            if (res < count) {
                res = count;
            }
        }

        return res;        
    }
}
