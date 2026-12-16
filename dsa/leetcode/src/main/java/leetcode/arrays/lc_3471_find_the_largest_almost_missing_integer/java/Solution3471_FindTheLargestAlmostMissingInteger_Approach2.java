package leetcode.arrays.lc_3471_find_the_largest_almost_missing_integer.java;

// Problem: Find the Largest Almost Missing Integer
// Approach 2/3: ✅ BEATS 100% | 💯 EASY BEGINNER FRIENDLY CODE | HASHMAP | ALL LANGUAGE
// Source: https://leetcode.com/problems/find-the-largest-almost-missing-integer/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3471 - Find the Largest Almost Missing Integer (Easy)
 *
 * You are given an integer array nums and an integer k.
 *
 * An integer x is almost missing from nums if x appears in exactly one subarray of size k within nums.
 *
 * Return the largest almost missing integer from nums. If no such integer exists, return -1.
 *
 * A subarray is a contiguous sequence of elements within an array.
 *
 * Example 1:
 *
 * Input: nums = [3,9,2,1,7], k = 3
 *
 * Output: 7
 *
 * Explanation:
 *
 * - 1 appears in 2 subarrays of size 3: [9, 2, 1] and [2, 1, 7].
 *
 * - 2 appears in 3 subarrays of size 3: [3, 9, 2], [9, 2, 1], [2, 1, 7].
 *
 * - 3 appears in 1 subarray of size 3: [3, 9, 2].
 *
 * - 7 appears in 1 subarray of size 3: [2, 1, 7].
 *
 * - 9 appears in 2 subarrays of size 3: [3, 9, 2], and [9, 2, 1].
 *
 * We return 7 since it is the largest integer that appears in exactly one subarray of size k.
 *
 * Example 2:
 *
 * Input: nums = [3,9,7,2,1,7], k = 4
 *
 * Output: 3
 *
 * Explanation:
 *
 * - 1 appears in 2 subarrays of size 4: [9, 7, 2, 1], [7, 2, 1, 7].
 *
 * - 2 appears in 3 subarrays of size 4: [3, 9, 7, 2], [9, 7, 2, 1], [7, 2, 1, 7].
 *
 * - 3 appears in 1 subarray of size 4: [3, 9, 7, 2].
 *
 * - 7 appears in 3 subarrays of size 4: [3, 9, 7, 2], [9, 7, 2, 1], [7, 2, 1, 7].
 *
 * - 9 appears in 2 subarrays of size 4: [3, 9, 7, 2], [9, 7, 2, 1].
 *
 * We return 3 since it is the largest and only integer that appears in exactly one subarray of size k.
 *
 * Example 3:
 *
 * Input: nums = [0,0], k = 1
 *
 * Output: -1
 *
 * Explanation:
 *
 * There is no integer that appears in only one subarray of size 1.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 50
 *
 * - 0 <= nums[i] <= 50
 *
 * - 1 <= k <= nums.length
 */
public class Solution3471_FindTheLargestAlmostMissingInteger_Approach2 {
    public int largestInteger(int[] nums, int k) {
        int n = nums.length;

        HashMap<Integer, Integer> mp = new HashMap<>();

        for (int i = 0; i < n; i++) {
            mp.put(nums[i], mp.getOrDefault(nums[i], 0) + 1);
        }

        if (k == nums.length) {
            int maxValue = Integer.MIN_VALUE;

            for (int i = 0; i < n; i++) {
                maxValue = Math.max(maxValue, nums[i]);
            }

            return maxValue;
        }

        if (k == 1) {
            int maxValue = -1;

            for (int i = 0; i < n; i++) {
                if (mp.get(nums[i]) == 1 && nums[i] > maxValue) {
                    maxValue = nums[i];
                }
            }

            return maxValue;
        }

        n = n - 1;

        if (nums[0] == nums[n]) {
            return -1;
        }

        if (mp.get(nums[0]) == 1 && mp.get(nums[n]) == 1) {
            return Math.max(nums[0], nums[n]);
        }

        if (mp.get(nums[0]) == 1 && mp.get(nums[n]) > 1) {
            return nums[0];
        }

        if (mp.get(nums[n]) == 1 && mp.get(nums[0]) > 1) {
            return nums[n];
        }

        return -1;
    }
}
