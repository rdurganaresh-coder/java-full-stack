package leetcode.arrays.lc_3424_minimum_cost_to_make_arrays_identical.java;

// Problem: Minimum Cost to Make Arrays Identical
// Approach 1/3: [Java/C++/Python] Sort
// Source: https://leetcode.com/problems/minimum-cost-to-make-arrays-identical/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3424 - Minimum Cost to Make Arrays Identical (Medium)
 *
 * You are given two integer arrays arr and brr of length n, and an integer k. You can perform the following
 * operations on arr any number of times:
 *
 * - Split arr into any number of contiguous subarrays and rearrange these subarrays in any order. This
 * operation has a fixed cost of k.
 *
 * -
 *
 * Choose any element in arr and add or subtract a positive integer x to it. The cost of this operation is x.
 *
 * Return the minimum total cost to make arr equal to brr.
 *
 * Example 1:
 *
 * Input: arr = [-7,9,5], brr = [7,-2,-5], k = 2
 *
 * Output: 13
 *
 * Explanation:
 *
 * - Split arr into two contiguous subarrays: [-7] and [9, 5] and rearrange them as [9, 5, -7], with a cost of 2.
 *
 * - Subtract 2 from element arr[0]. The array becomes [7, 5, -7]. The cost of this operation is 2.
 *
 * - Subtract 7 from element arr[1]. The array becomes [7, -2, -7]. The cost of this operation is 7.
 *
 * - Add 2 to element arr[2]. The array becomes [7, -2, -5]. The cost of this operation is 2.
 *
 * The total cost to make the arrays equal is 2 + 2 + 7 + 2 = 13.
 *
 * Example 2:
 *
 * Input: arr = [2,1], brr = [2,1], k = 0
 *
 * Output: 0
 *
 * Explanation:
 *
 * Since the arrays are already equal, no operations are needed, and the total cost is 0.
 *
 * Constraints:
 *
 * - 1 <= arr.length == brr.length <= 10^5
 *
 * - 0 <= k <= 2 * 10^10
 *
 * - -10^5 <= arr[i] <= 10^5
 *
 * - -10^5 <= brr[i] <= 10^5
 */
public class Solution3424_MinimumCostToMakeArraysIdentical_Approach1 {
    public long minCost(int[] a, int[] b, long k) {
            long res1 = 0, res2 = 0;
            for (int i = 0; i < a.length; ++i) {
                res1 += Math.abs(a[i] - b[i]);
            }
            Arrays.sort(a);
            Arrays.sort(b);
            for (int i = 0; i < a.length; ++i) {
                res2 += Math.abs(a[i] - b[i]);
            }
            return Math.min(res1, res2 + k);
        }
}
