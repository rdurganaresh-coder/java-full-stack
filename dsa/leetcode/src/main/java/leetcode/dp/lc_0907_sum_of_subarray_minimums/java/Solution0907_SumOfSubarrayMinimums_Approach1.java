package leetcode.dp.lc_0907_sum_of_subarray_minimums.java;

// Problem: Sum of Subarray Minimums
// Approach 1/2: 【Video】Stack Solution
// Source: https://leetcode.com/problems/sum-of-subarray-minimums/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #907 - Sum of Subarray Minimums (Medium)
 *
 * Given an array of integers arr, find the sum of min(b), where b ranges over every (contiguous) subarray
 * of arr. Since the answer may be large, return the answer modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: arr = [3,1,2,4]
 * Output: 17
 * Explanation:
 * Subarrays are [3], [1], [2], [4], [3,1], [1,2], [2,4], [3,1,2], [1,2,4], [3,1,2,4].
 * Minimums are 3, 1, 2, 4, 1, 1, 2, 1, 1, 1.
 * Sum is 17.
 *
 * Example 2:
 *
 * Input: arr = [11,81,94,43,3]
 * Output: 444
 *
 * Constraints:
 *
 * - 1 <= arr.length <= 3 * 10^4
 *
 * - 1 <= arr[i] <= 3 * 10^4
 */
public class Solution0907_SumOfSubarrayMinimums_Approach1 {
    public int sumSubarrayMins(int[] arr) {
        Stack<int[]> stack = new Stack<>();
        int[] res = new int[arr.length];
        
        for (int i = 0; i < arr.length; i++) {
            // use ">=" to deal with duplicate elements
            while (!stack.isEmpty() && stack.peek()[0] >= arr[i]) {
                stack.pop();
            }

            int j = stack.isEmpty() ? -1 : stack.peek()[1];
            res[i] = stack.isEmpty() ? arr[i] * (i + 1) : res[j] + arr[i] * (i - j);
            stack.push(new int[]{arr[i], i});
        }

        long MOD = (long) 1000000007;
        long ans = 0;

        for (int i = 0; i < arr.length; i++) {
            ans = (ans + (long) res[i]) % MOD;
        }
        return (int) ans;        
    }
}
