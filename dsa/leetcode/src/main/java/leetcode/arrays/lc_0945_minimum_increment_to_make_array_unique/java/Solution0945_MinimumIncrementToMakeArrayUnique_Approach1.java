package leetcode.arrays.lc_0945_minimum_increment_to_make_array_unique.java;

// Problem: Minimum Increment to Make Array Unique
// Approach 1/2: Official Editorial #1
// Source: https://leetcode.com/problems/minimum-increment-to-make-array-unique/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #945 - Minimum Increment to Make Array Unique (Medium)
 *
 * You are given an integer array nums. In one move, you can pick an index i where 0 <= i < nums.length and
 * increment nums[i] by 1.
 *
 * Return the minimum number of moves to make every value in nums unique.
 *
 * The test cases are generated so that the answer fits in a 32-bit integer.
 *
 * Example 1:
 *
 * Input: nums = [1,2,2]
 * Output: 1
 * Explanation: After 1 move, the array could be [1, 2, 3].
 *
 * Example 2:
 *
 * Input: nums = [3,2,1,2,1,7]
 * Output: 6
 * Explanation: After 6 moves, the array could be [3, 4, 1, 2, 5, 7].
 * It can be shown that it is impossible for the array to have all unique values with 5 or less moves.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - 0 <= nums[i] <= 10^5
 */
public class Solution0945_MinimumIncrementToMakeArrayUnique_Approach1 {

    public int minIncrementForUnique(int[] nums) {
        int minIncrements = 0;

        Arrays.sort(nums);

        for (int i = 1; i < nums.length; i++) {
            // Ensure each element is greater than its previous
            if (nums[i] <= nums[i - 1]) {
                // Add the required increment to minIncrements
                int increment = nums[i - 1] + 1 - nums[i];
                minIncrements += increment;

                // Set the element to be greater than its previous
                nums[i] = nums[i - 1] + 1;
            }
        }

        return minIncrements;
    }
}
