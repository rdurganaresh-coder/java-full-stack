package leetcode.two_pointers.lc_0283_move_zeroes.java;

// Problem: Move Zeroes
// Approach 3/3: NeetCode Optimal Java
// Source: https://leetcode.com/problems/move-zeroes/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #283 - Move Zeroes (Easy)
 *
 * Given an integer array nums, move all 0's to the end of it while maintaining the relative order of the
 * non-zero elements.
 *
 * Note that you must do this in-place without making a copy of the array.
 *
 * Example 1:
 *
 * Input: nums = [0,1,0,3,12]
 * Output: [1,3,12,0,0]
 *
 * Example 2:
 *
 * Input: nums = [0]
 * Output: [0]
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^4
 *
 * - -2^31 <= nums[i] <= 2^31 - 1
 *
 * Follow up: Could you minimize the total number of operations done?
 */
public class Solution0283_MoveZeroes_Approach3 {
    public void moveZeroes(int[] nums) {
        //Do not return anything, modify nums in-place instead.
        int l = 0;
        for(int r = 0; r < nums.length; r++)
            if(nums[r] != 0) {
                int tmp = nums[l];
                nums[l] = nums[r];
                nums[r] = tmp;
                l += 1;
            }
    }
}
