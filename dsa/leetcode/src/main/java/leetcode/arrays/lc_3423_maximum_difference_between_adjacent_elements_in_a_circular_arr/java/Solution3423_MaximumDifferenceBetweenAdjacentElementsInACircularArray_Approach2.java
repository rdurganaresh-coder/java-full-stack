package leetcode.arrays.lc_3423_maximum_difference_between_adjacent_elements_in_a_circular_arr.java;

// Problem: Maximum Difference Between Adjacent Elements in a Circular Array
// Approach 2/3: Using Brute Force |🚶‍♂️Example Walkthrough [C++/Python/Java]
// Source: https://leetcode.com/problems/maximum-difference-between-adjacent-elements-in-a-circular-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3423 - Maximum Difference Between Adjacent Elements in a Circular Array (Easy)
 *
 * Given a circular array nums, find the maximum absolute difference between adjacent elements.
 *
 * Note: In a circular array, the first and last elements are adjacent.
 *
 * Example 1:
 *
 * Input: nums = [1,2,4]
 *
 * Output: 3
 *
 * Explanation:
 *
 * Because nums is circular, nums[0] and nums[2] are adjacent. They have the maximum absolute difference of
 * |4 - 1| = 3.
 *
 * Example 2:
 *
 * Input: nums = [-5,-10,-5]
 *
 * Output: 5
 *
 * Explanation:
 *
 * The adjacent elements nums[0] and nums[1] have the maximum absolute difference of |-5 - (-10)| = 5.
 *
 * Constraints:
 *
 * - 2 <= nums.length <= 100
 *
 * - -100 <= nums[i] <= 100
 */
public class Solution3423_MaximumDifferenceBetweenAdjacentElementsInACircularArray_Approach2 {
    public int maxAdjacentDistance(int[] nums) {
        int maxi = 0;
        for (int i = 0; i < nums.length - 1; i++)
            maxi = Math.max(maxi, Math.abs(nums[i + 1] - nums[i]));
        maxi = Math.max(maxi, Math.abs(nums[nums.length - 1] - nums[0]));
        return maxi;
    }
}
