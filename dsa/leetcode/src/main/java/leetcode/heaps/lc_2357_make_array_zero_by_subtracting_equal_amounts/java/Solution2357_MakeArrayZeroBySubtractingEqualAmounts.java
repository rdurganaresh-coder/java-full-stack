package leetcode.heaps.lc_2357_make_array_zero_by_subtracting_equal_amounts.java;

// Problem: Make Array Zero by Subtracting Equal Amounts
// Approach 1/1: Java
// Source: https://leetcode.com/problems/make-array-zero-by-subtracting-equal-amounts/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2357 - Make Array Zero by Subtracting Equal Amounts (Easy)
 *
 * You are given a non-negative integer array nums. In one operation, you must:
 *
 * - Choose a positive integer x such that x is less than or equal to the smallest non-zero element in nums.
 *
 * - Subtract x from every positive element in nums.
 *
 * Return the minimum number of operations to make every element in nums equal to 0.
 *
 * Example 1:
 *
 * Input: nums = [1,5,0,3,5]
 * Output: 3
 * Explanation:
 * In the first operation, choose x = 1. Now, nums = [0,4,0,2,4].
 * In the second operation, choose x = 2. Now, nums = [0,2,0,0,2].
 * In the third operation, choose x = 2. Now, nums = [0,0,0,0,0].
 *
 * Example 2:
 *
 * Input: nums = [0]
 * Output: 0
 * Explanation: Each element in nums is already 0 so no operations are needed.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 100
 *
 * - 0 <= nums[i] <= 100
 */
public class Solution2357_MakeArrayZeroBySubtractingEqualAmounts {
    public int minimumOperations(int[] nums) {
        HashMap<Integer, Integer> mp = new HashMap<>();
            for(int it:nums){
                if (it!=0){
                    mp.put(it,0);
                }
            }
            return mp.size();
        }
    }
}
