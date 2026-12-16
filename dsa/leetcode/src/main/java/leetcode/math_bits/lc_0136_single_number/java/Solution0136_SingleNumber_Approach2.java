package leetcode.math_bits.lc_0136_single_number.java;

// Problem: Single Number
// Approach 2/2: NeetCode Optimal Java
// Source: https://leetcode.com/problems/single-number/

import java.util.*;

//We can use xor operation as it cancel out itself (i.e. only when values are different in binary representation then give output). See how xor operation works if confused.
/**
 * [PROBLEM STATEMENT]
 * #136 - Single Number (Easy)
 *
 * Given a non-empty array of integers nums, every element appears twice except for one. Find that single one.
 *
 * You must implement a solution with a linear runtime complexity and use only constant extra space.
 *
 * Example 1:
 *
 * Input: nums = [2,2,1]
 *
 * Output: 1
 *
 * Example 2:
 *
 * Input: nums = [4,1,2,1,2]
 *
 * Output: 4
 *
 * Example 3:
 *
 * Input: nums = [1]
 *
 * Output: 1
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 3 * 10^4
 *
 * - -3 * 10^4 <= nums[i] <= 3 * 10^4
 *
 * - Each element in the array appears twice except for one element which appears only once.
 */
public class Solution0136_SingleNumber_Approach2 {

    public int singleNumber(int[] nums) {
        int ans = nums[0];
        for (int i = 1; i < nums.length; i++) ans ^= nums[i];
        return ans;
    }
}
