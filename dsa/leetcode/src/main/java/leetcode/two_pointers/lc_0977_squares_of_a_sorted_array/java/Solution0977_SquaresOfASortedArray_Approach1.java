package leetcode.two_pointers.lc_0977_squares_of_a_sorted_array.java;

// Problem: Squares of a Sorted Array
// Approach 1/2: 【Video】Using two pointers
// Source: https://leetcode.com/problems/squares-of-a-sorted-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #977 - Squares of a Sorted Array (Easy)
 *
 * Given an integer array nums sorted in non-decreasing order, return an array of the squares of each number
 * sorted in non-decreasing order.
 *
 * Example 1:
 *
 * Input: nums = [-4,-1,0,3,10]
 * Output: [0,1,9,16,100]
 * Explanation: After squaring, the array becomes [16,1,0,9,100].
 * After sorting, it becomes [0,1,9,16,100].
 *
 * Example 2:
 *
 * Input: nums = [-7,-3,2,3,11]
 * Output: [4,9,9,49,121]
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^4
 *
 * - -10^4 <= nums[i] <= 10^4
 *
 * - nums is sorted in non-decreasing order.
 *
 * Follow up: Squaring each element and sorting the new array is very trivial, could you find an O(n)
 * solution using a different approach?
 */
public class Solution0977_SquaresOfASortedArray_Approach1 {
    public int[] sortedSquares(int[] nums) {
        int[] res = new int[nums.length];
        int left = 0;
        int right = nums.length - 1;

        for (int i = nums.length - 1; i >= 0; i--) {
            if (Math.abs(nums[left]) > Math.abs(nums[right])) {
                res[i] = nums[left] * nums[left];
                left++;
            } else {
                res[i] = nums[right] * nums[right];
                right--;
            }
        }
        return res;        
    }
}
