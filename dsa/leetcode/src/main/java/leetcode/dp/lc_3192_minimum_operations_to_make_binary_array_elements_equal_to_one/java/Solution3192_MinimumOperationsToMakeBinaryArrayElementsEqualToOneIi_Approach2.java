package leetcode.dp.lc_3192_minimum_operations_to_make_binary_array_elements_equal_to_one.java;

// Problem: Minimum Operations to Make Binary Array Elements Equal to One II
// Approach 2/3: "100% Beats | Greedy Flip State Simulation | O(n) Time O(1) Space | Java”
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
public class Solution3192_MinimumOperationsToMakeBinaryArrayElementsEqualToOneIi_Approach2 { 
    public int minOperations(int[] nums) {

        int operationCount = 0;
        int length = nums.length;

        // Represents current expected value after flips
        // (0 = no flip yet, 1 = flipped odd times)
        int currentFlipState = 0;

        for (int i = 0; i < length; i++) {

            // If current element equals the flip state,
            // we must flip from here
            if (nums[i] == currentFlipState) {
                currentFlipState = 1 - currentFlipState; // Toggle flip state
                operationCount++;
            }
        }

        return operationCount;
    }
}
