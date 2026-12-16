package leetcode.math_bits.lc_3190_find_minimum_operations_to_make_all_elements_divisible_by_thre.java;

// Problem: Find Minimum Operations to Make All Elements Divisible by Three
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/find-minimum-operations-to-make-all-elements-divisible-by-three/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3190 - Find Minimum Operations to Make All Elements Divisible by Three (Easy)
 *
 * You are given an integer array nums. In one operation, you can add or subtract 1 from any element of nums.
 *
 * Return the minimum number of operations to make all elements of nums divisible by 3.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3,4]
 *
 * Output: 3
 *
 * Explanation:
 *
 * All array elements can be made divisible by 3 using 3 operations:
 *
 * - Subtract 1 from 1.
 *
 * - Add 1 to 2.
 *
 * - Subtract 1 from 4.
 *
 * Example 2:
 *
 * Input: nums = [3,6,9]
 *
 * Output: 0
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 50
 *
 * - 1 <= nums[i] <= 50
 */
public class Solution3190_FindMinimumOperationsToMakeAllElementsDivisibleByThree_Approach1 {

    public int minimumOperations(int[] nums) {
        int sum = 0;
        for (int x : nums) {
            int rem = x % 3;
            sum += Math.min(rem, 3 - rem);
        }
        return sum;
    }
}
