package leetcode.arrays.lc_0674_longest_continuous_increasing_subsequence.java;

// Problem: Longest Continuous Increasing Subsequence
// Approach 3/3: Beats 100 % || Easy solution || Java
// Source: https://leetcode.com/problems/longest-continuous-increasing-subsequence/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #674 - Longest Continuous Increasing Subsequence (Easy)
 *
 * Given an unsorted array of integers nums, return the length of the longest continuous increasing
 * subsequence (i.e. subarray). The subsequence must be strictly increasing.
 *
 * A continuous increasing subsequence is defined by two indices l and r (l < r) such that it is [nums[l],
 * nums[l + 1], ..., nums[r - 1], nums[r]] and for each l <= i < r, nums[i] < nums[i + 1].
 *
 * Example 1:
 *
 * Input: nums = [1,3,5,4,7]
 * Output: 3
 * Explanation: The longest continuous increasing subsequence is [1,3,5] with length 3.
 * Even though [1,3,5,7] is an increasing subsequence, it is not continuous as elements 5 and 7 are
 * separated by element
 * 4.
 *
 * Example 2:
 *
 * Input: nums = [2,2,2,2,2]
 * Output: 1
 * Explanation: The longest continuous increasing subsequence is [2] with length 1. Note that it must be strictly
 * increasing.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^4
 *
 * - -10^9 <= nums[i] <= 10^9
 */
public class Solution0674_LongestContinuousIncreasingSubsequence_Approach3 {
    public int findLengthOfLCIS(int[] nums) {
        if(nums.length==1) {
            return 1;
        }
        int count=1;
        int max=1;
        for(int i=0;i<nums.length-1;i++) {
            if(nums[i]<nums[i+1]) {
                count++;
            } else {
                max=Math.max(count,max);
                count=1;
            }
        }
        max=Math.max(count,max);
        return max;
    }
}
