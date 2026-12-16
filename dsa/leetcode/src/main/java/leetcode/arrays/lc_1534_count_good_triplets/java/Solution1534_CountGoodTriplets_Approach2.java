package leetcode.arrays.lc_1534_count_good_triplets.java;

// Problem: Count Good Triplets
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/count-good-triplets/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1534 - Count Good Triplets (Easy)
 *
 * Given an array of integers arr, and three integers a, b and c. You need to find the number of good triplets.
 *
 * A triplet (arr[i], arr[j], arr[k]) is good if the following conditions are true:
 *
 * - 0 <= i < j < k < arr.length
 *
 * - |arr[i] - arr[j]| <= a
 *
 * - |arr[j] - arr[k]| <= b
 *
 * - |arr[i] - arr[k]| <= c
 *
 * Where |x| denotes the absolute value of x.
 *
 * Return the number of good triplets.
 *
 * Example 1:
 *
 * Input: arr = [3,0,1,1,9,7], a = 7, b = 2, c = 3
 * Output: 4
 * Explanation: There are 4 good triplets: [(3,0,1), (3,0,1), (3,1,1), (0,1,1)].
 *
 * Example 2:
 *
 * Input: arr = [1,1,2,2,3], a = 0, b = 0, c = 1
 * Output: 0
 * Explanation: No triplet satisfies all conditions.
 *
 * Constraints:
 *
 * - 3 <= arr.length <= 100
 *
 * - 0 <= arr[i] <= 1000
 *
 * - 0 <= a, b, c <= 1000
 */
public class Solution1534_CountGoodTriplets_Approach2 {

    public int countGoodTriplets(int[] arr, int a, int b, int c) {
        int ans = 0, n = arr.length;
        int[] sum = new int[1001];
        for (int j = 0; j < n; ++j) {
            for (int k = j + 1; k < n; ++k) {
                if (Math.abs(arr[j] - arr[k]) <= b) {
                    int lj = arr[j] - a, rj = arr[j] + a;
                    int lk = arr[k] - c, rk = arr[k] + c;
                    int l = Math.max(0, Math.max(lj, lk)), r = Math.min(
                        1000,
                        Math.min(rj, rk)
                    );
                    if (l <= r) {
                        if (l == 0) {
                            ans += sum[r];
                        } else {
                            ans += sum[r] - sum[l - 1];
                        }
                    }
                }
            }
            for (int k = arr[j]; k <= 1000; ++k) {
                ++sum[k];
            }
        }
        return ans;
    }
}
