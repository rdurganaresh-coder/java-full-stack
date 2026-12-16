package leetcode.arrays.lc_3375_minimum_operations_to_make_array_values_equal_to_k.java;

// Problem: Minimum Operations to Make Array Values Equal to K
// Approach 3/3: 🔥BEATS 💯%🎯 | Space: O(1) |✨SUPER EASY BEGINNERS👏| JAVA | JS | C | C++ | PYTHON | DART
// Source: https://leetcode.com/problems/minimum-operations-to-make-array-values-equal-to-k/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3375 - Minimum Operations to Make Array Values Equal to K (Easy)
 *
 * You are given an integer array nums and an integer k.
 *
 * An integer h is called valid if all values in the array that are strictly greater than h are identical.
 *
 * For example, if nums = [10, 8, 10, 8], a valid integer is h = 9 because all nums[i] > 9 are equal to 10,
 * but 5 is not a valid integer.
 *
 * You are allowed to perform the following operation on nums:
 *
 * - Select an integer h that is valid for the current values in nums.
 *
 * - For each index i where nums[i] > h, set nums[i] to h.
 *
 * Return the minimum number of operations required to make every element in nums equal to k. If it is
 * impossible to make all elements equal to k, return -1.
 *
 * Example 1:
 *
 * Input: nums = [5,2,5,4,5], k = 2
 *
 * Output: 2
 *
 * Explanation:
 *
 * The operations can be performed in order using valid integers 4 and then 2.
 *
 * Example 2:
 *
 * Input: nums = [2,1,2], k = 2
 *
 * Output: -1
 *
 * Explanation:
 *
 * It is impossible to make all the values equal to 2.
 *
 * Example 3:
 *
 * Input: nums = [9,7,5,3], k = 1
 *
 * Output: 4
 *
 * Explanation:
 *
 * The operations can be performed using valid integers in the order 7, 5, 3, and 1.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 100
 *
 * - 1 <= nums[i] <= 100
 *
 * - 1 <= k <= 100
 */
public class Solution3375_MinimumOperationsToMakeArrayValuesEqualToK_Approach3 {
    public int minOperations(int[] nums, int k) {
        Arrays.sort(nums);
        int countK = 0, greater = 0;
        int lastGreater = -1;
        boolean smallerExist = false;

        for (int num : nums) {
            if (num == k) {
                countK++;
            } else if (num > k) {
                if (lastGreater != num) {
                    lastGreater = num;
                    greater++;
                }
            } else {
                smallerExist = true;
            }
        }

        if (countK == nums.length) return 0;
        if (smallerExist) return -1;
        return greater;
    }
}
