package leetcode.two_pointers.lc_0016_3sum_closest.java;

// Problem: 3Sum Closest
// Approach 2/2: [Using Two Pointer🔥] | Easiest Explanation and Code🚀 | Java, Python, C++, JavaScript
// Source: https://leetcode.com/problems/3sum-closest/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #16 - 3Sum Closest (Medium)
 *
 * You are given an integer array nums of length n and an integer target.
 *
 * Find three integers at distinct indices in nums such that the sum is closest to target.
 *
 * Return the sum of the three integers.
 *
 * You may assume that each input would have exactly one solution.
 *
 * Example 1:
 *
 * Input: nums = [-1,2,1,-4], target = 1
 * Output: 2
 * Explanation: The sum that is closest to the target is 2. (-1 + 2 + 1 = 2).
 *
 * Example 2:
 *
 * Input: nums = [0,0,0], target = 1
 * Output: 0
 * Explanation: The sum that is closest to the target is 0. (0 + 0 + 0 = 0).
 *
 * Constraints:
 *
 * - 3 <= nums.length <= 500
 *
 * - -1000 <= nums[i] <= 1000
 *
 * - -10^4 <= target <= 10^4
 */
public class Solution0016_Problem3sumClosest_Approach2 {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int n = nums.length;
        int result = nums[0] + nums[1] + nums[2]; // Initial best guess

        for (int i = 0; i < n - 2; i++) {
            int left = i + 1, right = n - 1;

            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];

                if (Math.abs(target - sum) < Math.abs(target - result)) {
                    result = sum;
                }

                if (sum == target) return target;
                else if (sum < target) left++;
                else right--;
            }
        }

        return result;
    }
}
