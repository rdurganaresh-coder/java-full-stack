package leetcode.dp.lc_1191_k_concatenation_maximum_sum.java;

// Problem: K-Concatenation Maximum Sum
// Approach 1/1: Beats 100%
// Source: https://leetcode.com/problems/k-concatenation-maximum-sum/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1191 - K-Concatenation Maximum Sum (Medium)
 *
 * Given an integer array arr and an integer k, modify the array by repeating it k times.
 *
 * For example, if arr = [1, 2] and k = 3 then the modified array will be [1, 2, 1, 2, 1, 2].
 *
 * Return the maximum sub-array sum in the modified array. Note that the length of the sub-array can be 0
 * and its sum in that case is 0.
 *
 * As the answer can be very large, return the answer modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: arr = [1, 2], k = 3
 *
 * Output: 9
 *
 * Explanation:
 *
 * The concatenated array is [1, 2, 1, 2, 1, 2].
 *
 * The maximum-sum subarray is the entire array, with sum 1 + 2 + 1 + 2 + 1 + 2 = 9.
 *
 * Example 2:
 *
 * Input: arr = [1, -2, 1], k = 5
 *
 * Output: 2
 *
 * Explanation:
 *
 * The concatenated array is [1, -2, 1, 1, -2, 1, 1, -2, 1, 1, -2, 1, 1, -2, 1].
 *
 * The maximum-sum subarray is [1, 1], formed by the last element of one copy and the first element of the
 * next copy, with sum 1 + 1 = 2.
 *
 * Example 3:
 *
 * Input: arr = [-1, -2], k = 7
 *
 * Output: 0
 *
 * Explanation:
 *
 * Every element in the concatenated array is negative, so no subarray has a positive sum. Therefore, the
 * maximum possible sum is 0.
 *
 * Constraints:
 *
 * - 1 <= arr.length <= 10^5
 *
 * - 1 <= k <= 10^5
 *
 * - -10^4 <= arr[i] <= 10^4
 */
public class Solution1191_KConcatenationMaximumSum {
    public int kConcatenationMaxSum(int[] arr, int k) {
        int n = arr.length;
        long maxFirst=-(long)1e18;
        long sum=0;
        for(int i=0;i<n;i++){
            sum += arr[i];
            maxFirst = Math.max(maxFirst,sum);
        }

        long sm = 0;
        long max = -(long)1e18;
        long last = -1;
        for(int i=0;i<n;i++){
            sm = Math.max(sm+arr[i],arr[i]);
            max = Math.max(max,sm);

            if(i==n-1) last = sm;
        }

        long mod = (long)1e9+7;
        k--;
        if(max<0) return 0;
        if(k==0) return (int)(max%mod);

        if(sum>0){
            long next = (k-1)*sum + maxFirst;
            max = Math.max(max,last+next);
        }else{
            max = Math.max(max,last+maxFirst);
        }

        
        
        return (int)(max%mod);
    }
}
