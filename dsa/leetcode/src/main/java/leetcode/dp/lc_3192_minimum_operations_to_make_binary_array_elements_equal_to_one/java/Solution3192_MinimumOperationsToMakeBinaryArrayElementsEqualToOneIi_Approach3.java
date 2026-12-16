package leetcode.dp.lc_3192_minimum_operations_to_make_binary_array_elements_equal_to_one.java;

// Problem: Minimum Operations to Make Binary Array Elements Equal to One II
// Approach 3/3: ✅ 2 Flips per Block of Zeros → Count the Changes | One Pass | One Line
// Source: https://leetcode.com/problems/minimum-operations-to-make-binary-array-elements-equal-to-one-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3192 - Minimum Operations to Make Binary Array Elements Equal to One II (Medium)
 *
 * You are given a binary array nums.
 *
 * You can do the following operation on the array any number of times (possibly zero):
 *
 * - Choose any index i from the array and flip all the elements from index i to the end of the array.
 *
 * Flipping an element means changing its value from 0 to 1, and from 1 to 0.
 *
 * Return the minimum number of operations required to make all elements in nums equal to 1.
 *
 * Example 1:
 *
 * Input: nums = [0,1,1,0,1]
 *
 * Output: 4
 *
 * Explanation:
 *
 * We can do the following operations:
 *
 * - Choose the index i = 1. The resulting array will be nums = [0,0,0,1,0].
 *
 * - Choose the index i = 0. The resulting array will be nums = [1,1,1,0,1].
 *
 * - Choose the index i = 4. The resulting array will be nums = [1,1,1,0,0].
 *
 * - Choose the index i = 3. The resulting array will be nums = [1,1,1,1,1].
 *
 * Example 2:
 *
 * Input: nums = [1,0,0,0]
 *
 * Output: 1
 *
 * Explanation:
 *
 * We can do the following operation:
 *
 * - Choose the index i = 1. The resulting array will be nums = [1,1,1,1].
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - 0 <= nums[i] <= 1
 */
public class Solution3192_MinimumOperationsToMakeBinaryArrayElementsEqualToOneIi_Approach3 {
    public int minOperations(int[] nums) {
        int blocks = 0;  // blocks of zeros
        for (int i = 0; i < nums.length; i++)
            if (nums[i] == 0 && (i == 0 || nums[i - 1] == 1)) blocks++;  // a block starts here
        return 2 * blocks - (nums[nums.length - 1] == 0 ? 1 : 0);  // 2 flips each, but a block at the very end needs only 1
    }
}
