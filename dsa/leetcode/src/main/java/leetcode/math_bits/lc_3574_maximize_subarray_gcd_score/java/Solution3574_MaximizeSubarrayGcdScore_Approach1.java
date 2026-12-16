package leetcode.math_bits.lc_3574_maximize_subarray_gcd_score.java;

// Problem: Maximize Subarray GCD Score
// Approach 1/3: [Java/C++/Python] Pow of 2, Time O(n^2), Space O(1)
// Source: https://leetcode.com/problems/maximize-subarray-gcd-score/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3574 - Maximize Subarray GCD Score (Hard)
 *
 * You are given an array of positive integers nums and an integer k.
 *
 * You may perform at most k operations. In each operation, you can choose one element in the array and
 * double its value. Each element can be doubled at most once.
 *
 * The score of a contiguous subarray is defined as the product of its length and the greatest common
 * divisor (GCD) of all its elements.
 *
 * Your task is to return the maximum score that can be achieved by selecting a contiguous subarray from the
 * modified array.
 *
 * Note:
 *
 * - The greatest common divisor (GCD) of an array is the largest integer that evenly divides all the array
 * elements.
 *
 * Example 1:
 *
 * Input: nums = [2,4], k = 1
 *
 * Output: 8
 *
 * Explanation:
 *
 * - Double nums[0] to 4 using one operation. The modified array becomes [4, 4].
 *
 * - The GCD of the subarray [4, 4] is 4, and the length is 2.
 *
 * - Thus, the maximum possible score is 2 x 4 = 8.
 *
 * Example 2:
 *
 * Input: nums = [3,5,7], k = 2
 *
 * Output: 14
 *
 * Explanation:
 *
 * - Double nums[2] to 14 using one operation. The modified array becomes [3, 5, 14].
 *
 * - The GCD of the subarray [14] is 14, and the length is 1.
 *
 * - Thus, the maximum possible score is 1 x 14 = 14.
 *
 * Example 3:
 *
 * Input: nums = [5,5,5], k = 1
 *
 * Output: 15
 *
 * Explanation:
 *
 * - The subarray [5, 5, 5] has a GCD of 5, and its length is 3.
 *
 * - Since doubling any element doesn't improve the score, the maximum score is 3 x 5 = 15.
 *
 * Constraints:
 *
 * - 1 <= n == nums.length <= 1500
 *
 * - 1 <= nums[i] <= 10^9
 *
 * - 1 <= k <= n
 */
public class Solution3574_MaximizeSubarrayGcdScore_Approach1 {
    public long maxGCDScore(int[] A, int k) {
            int n = A.length, B[] = new int[n], low;
            long res = 0;
            for (int i = 0; i < n; i++) {
                int a = A[i], count = 0, minPow = Integer.MAX_VALUE;
                for (int j = i; j < n; j++) {
                    a = gcd(a, A[j]);
                    low = A[j] & -A[j];
                    if (low < minPow) {
                        minPow = low;
                        count = 0;
                    }
                    if (low == minPow) {
                        count++;
                    }
                    long cur = 1L * a * ((count <= k) ? 2 : 1) * (j - i + 1);
                    res = Math.max(res, cur);
                }
            }
            return res;
        }
    
        private int gcd(int a, int b) {
            return b == 0 ? a : gcd(b, a % b);
        }
}
