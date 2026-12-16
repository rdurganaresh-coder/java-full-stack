package leetcode.math_bits.lc_0462_minimum_moves_to_equal_array_elements_ii.java;

// Problem: Minimum Moves to Equal Array Elements II
// Approach 2/2: 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥
// Source: https://leetcode.com/problems/minimum-moves-to-equal-array-elements-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #462 - Minimum Moves to Equal Array Elements II (Medium)
 *
 * Given an integer array nums of size n, return the minimum number of moves required to make all array
 * elements equal.
 *
 * In one move, you can increment or decrement an element of the array by 1.
 *
 * Test cases are designed so that the answer will fit in a 32-bit integer.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3]
 * Output: 2
 * Explanation:
 * Only two moves are needed (remember each move increments or decrements one element):
 * [1,2,3]  =>  [2,2,3]  =>  [2,2,2]
 *
 * Example 2:
 *
 * Input: nums = [1,10,2,9]
 * Output: 16
 *
 * Constraints:
 *
 * - n == nums.length
 *
 * - 1 <= nums.length <= 10^5
 *
 * - -10^9 <= nums[i] <= 10^9
 */
public class Solution0462_MinimumMovesToEqualArrayElementsIi_Approach2 {
    public int minMoves2(int[] nums) {
        Arrays.sort(nums);
        int median = nums[nums.length / 2];
        long moves = 0;
        for (int num : nums) {
            moves += Math.abs(num - median);
        }
        return (int) moves;
    }
}
