package leetcode.dp.lc_3434_maximum_frequency_after_subarray_operation.java;

// Problem: Maximum Frequency After Subarray Operation
// Approach 1/3: [Java/C++/Python] One Pass, O(n)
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
public class Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach1 {
    public int maxFrequency(int[] A, int k) {
            Map<Integer, Integer> count = new HashMap<>();
            for (int a : A) {
                count.put(a, count.getOrDefault(a, 0) + 1);
            }
    
            int res = 0;
            for (int b : count.keySet()) {
                res = Math.max(res, kadane(A, k, b));
            }
    
            return count.getOrDefault(k, 0) + res;
        }
    
        private int kadane(int[] A, int k, int b) {
            int res = 0, cur = 0;
            for (int a : A) {
                if (a == k) {
                    cur--;
                }
                if (a == b) {
                    cur++;
                }
                if (cur < 0) {
                    cur = 0;
                }
                res = Math.max(res, cur);
            }
            return res;
        }
}
