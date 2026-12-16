package leetcode.arrays.lc_3224_minimum_array_changes_to_make_differences_equal.java;

// Problem: Minimum Array Changes to Make Differences Equal
// Approach 1/2: 12 Line Solution | NO HASHMAP | ONE SINGLE ARRAY | 3ms Beats 100%
// Source: https://leetcode.com/problems/minimum-array-changes-to-make-differences-equal/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3224 - Minimum Array Changes to Make Differences Equal (Medium)
 *
 * You are given an integer array nums of size n where n is even, and an integer k.
 *
 * You can perform some changes on the array, where in one change you can replace any element in the array
 * with any integer in the range from 0 to k.
 *
 * You need to perform some changes (possibly none) such that the final array satisfies the following condition:
 *
 * - There exists an integer X such that abs(a[i] - a[n - i - 1]) = X for all (0 <= i < n).
 *
 * Return the minimum number of changes required to satisfy the above condition.
 *
 * Example 1:
 *
 * Input: nums = [1,0,1,2,4,3], k = 4
 *
 * Output: 2
 *
 * Explanation:
 *
 * We can perform the following changes:
 *
 * - Replace nums[1] by 2. The resulting array is nums = [1,2,1,2,4,3].
 *
 * - Replace nums[3] by 3. The resulting array is nums = [1,2,1,3,4,3].
 *
 * The integer X will be 2.
 *
 * Example 2:
 *
 * Input: nums = [0,1,2,3,3,6,5,4], k = 6
 *
 * Output: 2
 *
 * Explanation:
 *
 * We can perform the following operations:
 *
 * - Replace nums[3] by 0. The resulting array is nums = [0,1,2,0,3,6,5,4].
 *
 * - Replace nums[4] by 4. The resulting array is nums = [0,1,2,0,4,6,5,4].
 *
 * The integer X will be 4.
 *
 * Constraints:
 *
 * - 2 <= n == nums.length <= 10^5
 *
 * - n is even.
 *
 * - 0 <= nums[i] <= k <= 10^5
 */
public class Solution3224_MinimumArrayChangesToMakeDifferencesEqual_Approach1 {
    public int minChanges(int[] nums, int k) {
        int n = nums.length, count = n / 2, ans = n;
        int[] diff = new int[k + 2];
        for(int i = 0; i < n / 2; i++) {
            int a = Math.min(nums[i], nums[n - 1 - i]), b = Math.max(nums[i], nums[n - 1 - i]);
            diff[Math.max(k - a, b) + 1]++;
            diff[b - a]--;
            diff[b - a + 1]++;
        }
        for(int i = 0; i <= k; i++) {
            count += diff[i];
            ans = Math.min(ans, count);
        }
        return ans;
    }
}
