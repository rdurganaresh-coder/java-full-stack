package leetcode.math_bits.lc_2206_divide_array_into_equal_pairs.java;

// Problem: Divide Array Into Equal Pairs
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/divide-array-into-equal-pairs/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2206 - Divide Array Into Equal Pairs (Easy)
 *
 * You are given an integer array nums consisting of 2 * n integers.
 *
 * You need to divide nums into n pairs such that:
 *
 * - Each element belongs to exactly one pair.
 *
 * - The elements present in a pair are equal.
 *
 * Return true if nums can be divided into n pairs, otherwise return false.
 *
 * Example 1:
 *
 * Input: nums = [3,2,3,2,2,2]
 * Output: true
 * Explanation:
 * There are 6 elements in nums, so they should be divided into 6 / 2 = 3 pairs.
 * If nums is divided into the pairs (2, 2), (3, 3), and (2, 2), it will satisfy all the conditions.
 *
 * Example 2:
 *
 * Input: nums = [1,2,3,4]
 * Output: false
 * Explanation:
 * There is no way to divide nums into 4 / 2 = 2 pairs such that the pairs satisfy every condition.
 *
 * Constraints:
 *
 * - nums.length == 2 * n
 *
 * - 1 <= n <= 500
 *
 * - 1 <= nums[i] <= 500
 */
public class Solution2206_DivideArrayIntoEqualPairs_Approach3 {

    public boolean divideArray(int[] nums) {
        // Find maximum value in array
        int maxNum = 0;
        for (int num : nums) {
            maxNum = Math.max(num, maxNum);
        }

        // Toggle pair status for each number
        boolean[] needsPair = new boolean[maxNum + 1];
        for (int num : nums) {
            needsPair[num] = !needsPair[num];
        }

        // Check if any number remains unpaired
        for (int num : nums) {
            if (needsPair[num]) {
                return false;
            }
        }

        return true;
    }
}
