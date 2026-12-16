package leetcode.binary_search.lc_1004_max_consecutive_ones_iii.java;

// Problem: Max Consecutive Ones III
// Approach 2/2: 【Video】Sliding Window Technique with Two Pointers
// Source: https://leetcode.com/problems/max-consecutive-ones-iii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1004 - Max Consecutive Ones III (Medium)
 *
 * Given a binary array nums and an integer k, return the maximum number of consecutive 1's in the array if
 * you can flip at most k 0's.
 *
 * Example 1:
 *
 * Input: nums = [1,1,1,0,0,0,1,1,1,1,0], k = 2
 * Output: 6
 * Explanation: [1,1,1,0,0,1,1,1,1,1,1]
 * Bolded numbers were flipped from 0 to 1. The longest subarray is underlined.
 *
 * Example 2:
 *
 * Input: nums = [0,0,1,1,0,0,1,1,1,0,1,1,0,0,0,1,1,1,1], k = 3
 * Output: 10
 * Explanation: [0,0,1,1,1,1,1,1,1,1,1,1,0,0,0,1,1,1,1]
 * Bolded numbers were flipped from 0 to 1. The longest subarray is underlined.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - nums[i] is either 0 or 1.
 *
 * - 0 <= k <= nums.length
 */
public class Solution1004_MaxConsecutiveOnesIii_Approach2 {
    public int longestOnes(int[] nums, int k) {
        int left = 0;

        for (int right = 0; right < nums.length; right++) {
            if (nums[right] == 0) {
                k--;
            }

            if (k < 0) {
                if (nums[left] == 0) {
                    k++;
                }
                left++;
            }
        }

        return nums.length - left;        
    }
}
