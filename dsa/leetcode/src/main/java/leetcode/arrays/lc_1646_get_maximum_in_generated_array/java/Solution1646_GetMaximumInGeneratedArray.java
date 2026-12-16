package leetcode.arrays.lc_1646_get_maximum_in_generated_array.java;

// Problem: Get Maximum in Generated Array
// Approach 1/1: Solution much similar to DP approach || Beats 100%
// Source: https://leetcode.com/problems/get-maximum-in-generated-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1646 - Get Maximum in Generated Array (Easy)
 *
 * You are given an integer n. A 0-indexed integer array nums of length n + 1 is generated in the following way:
 *
 * - nums[0] = 0
 *
 * - nums[1] = 1
 *
 * - nums[2 * i] = nums[i] when 2 <= 2 * i <= n
 *
 * - nums[2 * i + 1] = nums[i] + nums[i + 1] when 2 <= 2 * i + 1 <= n
 *
 * Return the maximum integer in the array nums.
 *
 * Example 1:
 *
 * Input: n = 7
 * Output: 3
 * Explanation: According to the given rules:
 *   nums[0] = 0
 *   nums[1] = 1
 *   nums[(1 * 2) = 2] = nums[1] = 1
 *   nums[(1 * 2) + 1 = 3] = nums[1] + nums[2] = 1 + 1 = 2
 *   nums[(2 * 2) = 4] = nums[2] = 1
 *   nums[(2 * 2) + 1 = 5] = nums[2] + nums[3] = 1 + 2 = 3
 *   nums[(3 * 2) = 6] = nums[3] = 2
 *   nums[(3 * 2) + 1 = 7] = nums[3] + nums[4] = 2 + 1 = 3
 * Hence, nums = [0,1,1,2,1,3,2,3], and the maximum is max(0,1,1,2,1,3,2,3) = 3.
 *
 * Example 2:
 *
 * Input: n = 2
 * Output: 1
 * Explanation: According to the given rules, nums = [0,1,1]. The maximum is max(0,1,1) = 1.
 *
 * Example 3:
 *
 * Input: n = 3
 * Output: 2
 * Explanation: According to the given rules, nums = [0,1,1,2]. The maximum is max(0,1,1,2) = 2.
 *
 * Constraints:
 *
 * - 0 <= n <= 100
 */
public class Solution1646_GetMaximumInGeneratedArray {
    public int getMaximumGenerated(int n) {
        if(n == 0) return 0;
        if(n == 1) return 1;

        int[] arr = new int[n + 1];
        arr[0] = 0;
        arr[1] = 1;

        int max = Integer.MIN_VALUE;

        for(int i = 2; i <= n; i++) {
            if(i % 2 == 0) {
                int idx = i / 2;
                arr[i] = arr[idx];
                
            } else {
                int temp = i - 1;
                int idx = temp / 2;
                arr[i] = arr[idx] + arr[idx + 1];
            }
            max = Math.max(max, arr[i]);
        }

        return max;
    }
}
