package leetcode.binary_search.lc_2111_minimum_operations_to_make_the_array_k_increasing.java;

// Problem: Minimum Operations to Make the Array K-Increasing
// Approach 1/1: LIS O(nlogn)
// Source: https://leetcode.com/problems/minimum-operations-to-make-the-array-k-increasing/

import java.util.*;

import java.util.Arrays;

/**
 * [PROBLEM STATEMENT]
 * #2111 - Minimum Operations to Make the Array K-Increasing (Hard)
 *
 * You are given a 0-indexed array arr consisting of n positive integers, and a positive integer k.
 *
 * The array arr is called K-increasing if arr[i-k] <= arr[i] holds for every index i, where k <= i <= n-1.
 *
 * - For example, arr = [4, 1, 5, 2, 6, 2] is K-increasing for k = 2 because:
 *
 * - arr[0] <= arr[2] (4 <= 5)
 *
 * - arr[1] <= arr[3] (1 <= 2)
 *
 * - arr[2] <= arr[4] (5 <= 6)
 *
 * - arr[3] <= arr[5] (2 <= 2)
 *
 * - However, the same arr is not K-increasing for k = 1 (because arr[0] > arr[1]) or k = 3 (because arr[0]
 * > arr[3]).
 *
 * In one operation, you can choose an index i and change arr[i] into any positive integer.
 *
 * Return the minimum number of operations required to make the array K-increasing for the given k.
 *
 * Example 1:
 *
 * Input: arr = [5,4,3,2,1], k = 1
 * Output: 4
 * Explanation:
 * For k = 1, the resultant array has to be non-decreasing.
 * Some of the K-increasing arrays that can be formed are [5,6,7,8,9], [1,1,1,1,1], [2,2,3,4,4]. All of them
 * require 4 operations.
 * It is suboptimal to change the array to, for example, [6,7,8,9,10] because it would take 5 operations.
 * It can be shown that we cannot make the array K-increasing in less than 4 operations.
 *
 * Example 2:
 *
 * Input: arr = [4,1,5,2,6,2], k = 2
 * Output: 0
 * Explanation:
 * This is the same example as the one in the problem description.
 * Here, for every index i where 2 <= i <= 5, arr[i-2] <= arr[i].
 * Since the given array is already K-increasing, we do not need to perform any operations.
 *
 * Example 3:
 *
 * Input: arr = [4,1,5,2,6,2], k = 3
 * Output: 2
 * Explanation:
 * Indices 3 and 5 are the only ones not satisfying arr[i-3] <= arr[i] for 3 <= i <= 5.
 * One of the ways we can make the array K-increasing is by changing arr[3] to 4 and arr[5] to 5.
 * The array will now be [4,1,5,4,6,5].
 * Note that there can be other ways to make the array K-increasing, but none of them require less than 2
 * operations.
 *
 * Constraints:
 *
 * - 1 <= arr.length <= 10^5
 *
 * - 1 <= arr[i], k <= arr.length
 */
public class Solution2111_MinimumOperationsToMakeTheArrayKIncreasing {
    static int[] ends = new int[(int) 1e5];
    static boolean[] seen = new boolean[(int) 1e5];
    static int m, n;

    public int kIncreasing(int[] arr, int k) {
        n = arr.length;
        Arrays.fill(seen, 0,n,false);
        int ans = 0;
        for (int i = 0, p, index, cnt; i < n; i++) {
            if(seen[i])continue;
            p = i;
            m = 0;
            cnt = 0;

            while (p < n){
                index = bs(arr[p]);
                if(index == -1){
                    ends[m++] = arr[p];
                } else {
                    ends[index] = arr[p];
                }
                seen[p] = true;
                cnt++;
                p+=k;
            }
            ans += cnt-m;
        }
        return ans;
    }

    int bs(int target){
        int l = 0, r = m-1, ans = -1;
        while (l <= r){
            int mid = l+((r-l)>>1);
            if(ends[mid] > target){
                r = mid-1;
                ans = mid;
            } else l = mid+1;
        }
        return ans;
    }
}
