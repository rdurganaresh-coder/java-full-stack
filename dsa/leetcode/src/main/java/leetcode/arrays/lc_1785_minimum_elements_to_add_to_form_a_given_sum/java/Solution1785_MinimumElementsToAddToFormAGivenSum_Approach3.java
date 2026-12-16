package leetcode.arrays.lc_1785_minimum_elements_to_add_to_form_a_given_sum.java;

// Problem: Minimum Elements to Add to Form a Given Sum
// Approach 3/3: ||  1ms  ||  Beats 100 %  ||  5 Lines  ||  Java  ||   TC : O(N)  ||  SC: O(1)  ||
// Source: https://leetcode.com/problems/minimum-elements-to-add-to-form-a-given-sum/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1785 - Minimum Elements to Add to Form a Given Sum (Medium)
 *
 * You are given an integer array nums and two integers limit and goal. The array nums has an interesting
 * property that abs(nums[i]) <= limit.
 *
 * Return the minimum number of elements you need to add to make the sum of the array equal to goal. The
 * array must maintain its property that abs(nums[i]) <= limit.
 *
 * Note that abs(x) equals x if x >= 0, and -x otherwise.
 *
 * Example 1:
 *
 * Input: nums = [1,-1,1], limit = 3, goal = -4
 * Output: 2
 * Explanation: You can add -2 and -3, then the sum of the array will be 1 - 1 + 1 - 2 - 3 = -4.
 *
 * Example 2:
 *
 * Input: nums = [1,-10,9,1], limit = 100, goal = 0
 * Output: 1
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - 1 <= limit <= 10^6
 *
 * - -limit <= nums[i] <= limit
 *
 * - -10^9 <= goal <= 10^9
 */
public class Solution1785_MinimumElementsToAddToFormAGivenSum_Approach3 {
    public int minElements(int[] nums, int limit, int goal){
        long sum = 0;

        for (int x : nums) sum += x;

        if(sum == goal)return 0;

        long target = Math.abs(goal - sum);

        return (int)((target + limit - 1) / limit);
    }
}
