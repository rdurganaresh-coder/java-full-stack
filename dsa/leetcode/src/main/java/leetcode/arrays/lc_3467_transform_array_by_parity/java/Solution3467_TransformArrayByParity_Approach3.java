package leetcode.arrays.lc_3467_transform_array_by_parity.java;

// Problem: Transform Array by Parity
// Approach 3/3: ⚡ Transforming Arrays with Two Pointers — Beats 100%
// Source: https://leetcode.com/problems/transform-array-by-parity/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3467 - Transform Array by Parity (Easy)
 *
 * You are given an integer array nums. Transform nums by performing the following operations in the exact
 * order specified:
 *
 * - Replace each even number with 0.
 *
 * - Replace each odd numbers with 1.
 *
 * - Sort the modified array in non-decreasing order.
 *
 * Return the resulting array after performing these operations.
 *
 * Example 1:
 *
 * Input: nums = [4,3,2,1]
 *
 * Output: [0,0,1,1]
 *
 * Explanation:
 *
 * - Replace the even numbers (4 and 2) with 0 and the odd numbers (3 and 1) with 1. Now, nums = [0, 1, 0, 1].
 *
 * - After sorting nums in non-descending order, nums = [0, 0, 1, 1].
 *
 * Example 2:
 *
 * Input: nums = [1,5,1,4,2]
 *
 * Output: [0,0,1,1,1]
 *
 * Explanation:
 *
 * - Replace the even numbers (4 and 2) with 0 and the odd numbers (1, 5 and 1) with 1. Now, nums = [1, 1,
 * 1, 0, 0].
 *
 * - After sorting nums in non-descending order, nums = [0, 0, 1, 1, 1].
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 100
 *
 * - 1 <= nums[i] <= 1000
 */
public class Solution3467_TransformArrayByParity_Approach3 {
    public int[] transformArray(int[] nums) {
        int[] res = new int[nums.length];
        int left = 0, right = nums.length - 1;
        for ( int i = 0; i < nums.length; i++) {
            if( nums[i] % 2 == 0 ) {
                res[left] = 0;
                left++;
            }
            else{
                res[right] = 1;
                right--;
            }
        }
        return res;
    }
}
