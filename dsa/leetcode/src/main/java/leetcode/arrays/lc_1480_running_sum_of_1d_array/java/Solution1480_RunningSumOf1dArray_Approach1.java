package leetcode.arrays.lc_1480_running_sum_of_1d_array.java;

// Problem: Running Sum of 1d Array
// Approach 1/2: 🚀Best Optimal Solution | Beats 100% | Java | C++ | Python | JavaScript
// Source: https://leetcode.com/problems/running-sum-of-1d-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1480 - Running Sum of 1d Array (Easy)
 *
 * Given an array nums. We define a running sum of an array as runningSum[i] = sum(nums[0]...nums[i]).
 *
 * Return the running sum of nums.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3,4]
 * Output: [1,3,6,10]
 * Explanation: Running sum is obtained as follows: [1, 1+2, 1+2+3, 1+2+3+4].
 *
 * Example 2:
 *
 * Input: nums = [1,1,1,1,1]
 * Output: [1,2,3,4,5]
 * Explanation: Running sum is obtained as follows: [1, 1+1, 1+1+1, 1+1+1+1, 1+1+1+1+1].
 *
 * Example 3:
 *
 * Input: nums = [3,1,2,10,1]
 * Output: [3,4,6,16,17]
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 1000
 *
 * - -10^6 <= nums[i] <= 10^6
 */
public class Solution1480_RunningSumOf1dArray_Approach1 {
    public int[] runningSum(int[] nums) {

        for(int i = 1; i < nums.length; i++){
            nums[i] += nums[i - 1];
        }

        return nums;
    }
}
