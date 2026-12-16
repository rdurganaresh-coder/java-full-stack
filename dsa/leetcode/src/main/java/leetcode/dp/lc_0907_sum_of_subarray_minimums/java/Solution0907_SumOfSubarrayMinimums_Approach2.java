package leetcode.dp.lc_0907_sum_of_subarray_minimums.java;

// Problem: Sum of Subarray Minimums
// Approach 2/2: NeetCode Optimal Java
// Source: https://leetcode.com/problems/sum-of-subarray-minimums/

import java.util.*;

/*-------------------------------
  Time Complexity: O(n)
  Space Complexity: O(n)
-------------------------------*/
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
public class Solution0907_SumOfSubarrayMinimums_Approach2 {
    public int sumSubarrayMins(int[] arr) {
        int MOD = 1000000007;
        int res = 0;
        int[] extendedArr = new int[arr.length + 2];

        for (int i = 0; i < arr.length; i++) {
            extendedArr[i + 1] = arr[i];
        }
        extendedArr[0] = Integer.MIN_VALUE;
        extendedArr[extendedArr.length - 1] = Integer.MIN_VALUE;

        Stack<int[]> stack = new Stack<>(); // (index, num)

        for (int i = 0; i < extendedArr.length; i++) {
            while (!stack.isEmpty() && extendedArr[i] < stack.peek()[1]) {
                int[] popped = stack.pop();
                int j = popped[0];
                int m = popped[1];
                int left = j - (stack.isEmpty() ? -1 : stack.peek()[0]);
                int right = i - j;
                res = (int) ((res + (long) m * left * right) % MOD);
            }
            stack.push(new int[] { i, extendedArr[i] });
        }

        return res;
    }
}
