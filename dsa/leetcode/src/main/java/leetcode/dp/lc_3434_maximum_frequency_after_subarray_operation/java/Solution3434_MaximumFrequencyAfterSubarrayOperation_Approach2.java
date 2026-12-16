package leetcode.dp.lc_3434_maximum_frequency_after_subarray_operation.java;

// Problem: Maximum Frequency After Subarray Operation
// Approach 2/3: 100%Beat || Using HashMap || Counting Freq
// Source: https://leetcode.com/problems/maximum-frequency-after-subarray-operation/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3434 - Maximum Frequency After Subarray Operation (Medium)
 *
 * You are given an array nums of length n. You are also given an integer k.
 *
 * You perform the following operation on nums once:
 *
 * - Select a subarray nums[i..j] where 0 <= i <= j <= n - 1.
 *
 * - Select an integer x and add x to all the elements in nums[i..j].
 *
 * Find the maximum frequency of the value k after the operation.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3,4,5,6], k = 1
 *
 * Output: 2
 *
 * Explanation:
 *
 * After adding -5 to nums[2..5], 1 has a frequency of 2 in [1, 2, -2, -1, 0, 1].
 *
 * Example 2:
 *
 * Input: nums = [10,2,3,4,5,5,4,3,2,2], k = 10
 *
 * Output: 4
 *
 * Explanation:
 *
 * After adding 8 to nums[1..9], 10 has a frequency of 4 in [10, 10, 11, 12, 13, 13, 12, 11, 10, 10].
 *
 * Constraints:
 *
 * - 1 <= n == nums.length <= 10^5
 *
 * - 1 <= nums[i] <= 50
 *
 * - 1 <= k <= 50
 */
public class Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach2 {
    public static int solve(int[] nums, int k) {
        int k_freq = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i : nums) {
            map.put(i, map.getOrDefault(i, 0) + 1);
        }
        
        if (map.containsKey(k)) {
            k_freq += map.get(k);
        }
        
        int max = 0;
        
        for (int v = 1; v <= 50; v++) {
            if (v == k) continue;            
            int curr_sum = 0;
            int temp_max = 0;
            for (int num : nums) {
                if (num == v) {
                    curr_sum += 1;
                } else if (num == k) {
                    curr_sum -= 1;
                }

                if (curr_sum < 0) {
                    curr_sum = 0;
                }

                if (curr_sum > temp_max) {
                    temp_max = curr_sum;
                }
            }

            if (temp_max > max) {
                max = temp_max;
            }
        }

        int maxfreq = k_freq + max;
        return maxfreq;
    }

    public int maxFrequency(int[] nums, int k) {
        return solve(nums, k);
    }
}
