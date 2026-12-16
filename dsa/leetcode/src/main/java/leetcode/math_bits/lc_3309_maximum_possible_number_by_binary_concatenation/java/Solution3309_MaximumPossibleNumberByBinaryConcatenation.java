package leetcode.math_bits.lc_3309_maximum_possible_number_by_binary_concatenation.java;

// Problem: Maximum Possible Number by Binary Concatenation
// Approach 1/1: 3309. Maximum Possible Number by Binary Concatenation | Space & Time Complexity : O(1)
// Source: https://leetcode.com/problems/maximum-possible-number-by-binary-concatenation/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3309 - Maximum Possible Number by Binary Concatenation (Medium)
 *
 * You are given an array of integers nums of size 3.
 *
 * Return the maximum possible number whose binary representation can be formed by concatenating the binary
 * representation of all elements in nums in some order.
 *
 * Note that the binary representation of any number does not contain leading zeros.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3]
 *
 * Output: 30
 *
 * Explanation:
 *
 * Concatenate the numbers in the order [3, 1, 2] to get the result "11110", which is the binary
 * representation of 30.
 *
 * Example 2:
 *
 * Input: nums = [2,8,16]
 *
 * Output: 1296
 *
 * Explanation:
 *
 * Concatenate the numbers in the order [2, 8, 16] to get the result "10100010000", which is the binary
 * representation of 1296.
 *
 * Constraints:
 *
 * - nums.length == 3
 *
 * - 1 <= nums[i] <= 127
 */
public class Solution3309_MaximumPossibleNumberByBinaryConcatenation {
    public int maxGoodNumber(int[] nums) {
        int[][] combinations = {
            {nums[0], nums[1], nums[2]},
            {nums[0], nums[2], nums[1]},
            {nums[1], nums[0], nums[2]},
            {nums[1], nums[2], nums[0]},
            {nums[2], nums[0], nums[1]},
            {nums[2], nums[1], nums[0]},
        };

        long max = 0;
        
        for(int i = 0; i < 6; i++){
            long res = 0;
            for(int j = 0; j < 3; j++){
                int num = combinations[i][j];
                int digits = Integer.SIZE - Integer.numberOfLeadingZeros(num);

                res = (res << digits) + num;
            }
            max = Math.max(max, res);
        }
        return (int)(max);
    }
}
