package leetcode.arrays.lc_0485_max_consecutive_ones.java;

// Problem: Max Consecutive Ones
// Approach 1/3: Beats 98% .... Easier than you can imagine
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
public class Solution0485_MaxConsecutiveOnes_Approach1 {
    public int findMaxConsecutiveOnes(int[] nums) {
        int maxCnt = 0;
        int curCnt = 0;
        for(int n : nums){
            if(n == 1)
                curCnt++;
            else{
                maxCnt = Math.max(maxCnt, curCnt);
                curCnt = 0;
            }
        }
        return maxCnt>curCnt ? maxCnt : curCnt;
    }
}
