package leetcode.math_bits.lc_0453_minimum_moves_to_equal_array_elements.java;

// Problem: Minimum Moves to Equal Array Elements
// Approach 2/3: *NO AI SLOP* EZ IF THE MATH CLICKS! (BONUS : FENWICK TREE OVERKILL)
// Source: https://leetcode.com/problems/minimum-moves-to-equal-array-elements/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #453 - Minimum Moves to Equal Array Elements (Medium)
 *
 * You are given an integer array nums of size n.
 *
 * Return the minimum number of moves required to make all array elements equal.
 *
 * In one move, you must increment n - 1 elements of the array by 1.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3]
 * Output: 3
 * Explanation: Only three moves are needed (remember each move increments two elements):
 * [1,2,3]  =>  [2,3,3]  =>  [3,4,3]  =>  [4,4,4]
 *
 * Example 2:
 *
 * Input: nums = [1,1,1]
 * Output: 0
 *
 * Constraints:
 *
 * - n == nums.length
 *
 * - 1 <= nums.length <= 10^5
 *
 * - -10^9 <= nums[i] <= 10^9
 *
 * - The answer is guaranteed to fit in a 32-bit integer.
 */
public class Solution0453_MinimumMovesToEqualArrayElements_Approach2 {
    public int minMoves(int[] nums) {
        int sum = 0, min = Integer.MAX_VALUE;
        for (int x : nums) {
            sum += x;
            min = Math.min(min, x);
        }
        return sum - nums.length * min;
    }
}
