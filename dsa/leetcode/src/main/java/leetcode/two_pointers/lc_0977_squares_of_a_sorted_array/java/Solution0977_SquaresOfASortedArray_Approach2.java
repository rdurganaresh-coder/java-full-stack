package leetcode.two_pointers.lc_0977_squares_of_a_sorted_array.java;

// Problem: Squares of a Sorted Array
// Approach 2/2: NeetCode Optimal Java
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
public class Solution0977_SquaresOfASortedArray_Approach2 {

    public int[] sortedSquares(int[] nums) {

        int[] result = new int[nums.length];

        int right = nums.length - 1;
        int left = 0;
        int resultIndex = result.length - 1;
        while (left <= right) {

            if (nums[left] * nums[left] >= nums[right] * nums[right]) {
                result[resultIndex] = nums[left] * nums[left];
                left++;
            } else {
                result[resultIndex] = nums[right] * nums[right];
                right--;
            }
            resultIndex--;
        }

        return result;
    }
}
