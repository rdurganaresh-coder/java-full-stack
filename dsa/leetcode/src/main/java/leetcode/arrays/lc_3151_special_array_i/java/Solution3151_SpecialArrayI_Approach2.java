package leetcode.arrays.lc_3151_special_array_i.java;

// Problem: Special Array I
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/special-array-i/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3151 - Special Array I (Easy)
 *
 * An array is considered special if the parity of every pair of adjacent elements is different. In other
 * words, one element in each pair must be even, and the other must be odd.
 *
 * You are given an array of integers nums. Return true if nums is a special array, otherwise, return false.
 *
 * Example 1:
 *
 * Input: nums = [1]
 *
 * Output: true
 *
 * Explanation:
 *
 * There is only one element. So the answer is true.
 *
 * Example 2:
 *
 * Input: nums = [2,1,4]
 *
 * Output: true
 *
 * Explanation:
 *
 * There is only two pairs: (2,1) and (1,4), and both of them contain numbers with different parity. So the
 * answer is true.
 *
 * Example 3:
 *
 * Input: nums = [4,3,1,6]
 *
 * Output: false
 *
 * Explanation:
 *
 * nums[1] and nums[2] are both odd. So the answer is false.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 100
 *
 * - 1 <= nums[i] <= 100
 */
public class Solution3151_SpecialArrayI_Approach2 {

    public boolean isArraySpecial(int[] nums) {
        // Iterate through indexes 0 to n - 1
        for (int index = 0; index < nums.length - 1; index++) {
            // Compare the parities using bitwise operations
            if (((nums[index] & 1) ^ (nums[index + 1] & 1)) == 0) {
                // If the two adjacent numbers have the same parity, return false
                return false;
            }
        }

        // Return true if no pair of adjacent numbers with the same parity are found
        return true;
    }
}
