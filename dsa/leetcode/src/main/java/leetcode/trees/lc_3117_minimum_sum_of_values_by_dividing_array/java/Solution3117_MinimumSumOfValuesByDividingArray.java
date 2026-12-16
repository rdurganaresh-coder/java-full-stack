package leetcode.trees.lc_3117_minimum_sum_of_values_by_dividing_array.java;

// Problem: Minimum Sum of Values by Dividing Array
// Approach 1/1: Bitwise AND DP | O(m × n × 31) | 100% Beat
// Source: https://leetcode.com/problems/minimum-sum-of-values-by-dividing-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3117 - Minimum Sum of Values by Dividing Array (Hard)
 *
 * You are given two arrays nums and andValues of length n and m respectively.
 *
 * The value of an array is equal to the last element of that array.
 *
 * You have to divide nums into m disjoint contiguous subarrays such that for the i^th subarray [l_i, r_i],
 * the bitwise AND of the subarray elements is equal to andValues[i], in other words, nums[l_i] & nums[l_i +
 * 1] & ... & nums[r_i] == andValues[i] for all 1 <= i <= m, where & represents the bitwise AND operator.
 *
 * Return the minimum possible sum of the values of the m subarrays nums is divided into. If it is not
 * possible to divide nums into m subarrays satisfying these conditions, return -1.
 *
 * Example 1:
 *
 * Input: nums = [1,4,3,3,2], andValues = [0,3,3,2]
 *
 * Output: 12
 *
 * Explanation:
 *
 * The only possible way to divide nums is:
 *
 * - [1,4] as 1 & 4 == 0.
 *
 * - [3] as the bitwise AND of a single element subarray is that element itself.
 *
 * - [3] as the bitwise AND of a single element subarray is that element itself.
 *
 * - [2] as the bitwise AND of a single element subarray is that element itself.
 *
 * The sum of the values for these subarrays is 4 + 3 + 3 + 2 = 12.
 *
 * Example 2:
 *
 * Input: nums = [2,3,5,7,7,7,5], andValues = [0,7,5]
 *
 * Output: 17
 *
 * Explanation:
 *
 * There are three ways to divide nums:
 *
 * - [[2,3,5],[7,7,7],[5]] with the sum of the values 5 + 7 + 5 == 17.
 *
 * - [[2,3,5,7],[7,7],[5]] with the sum of the values 7 + 7 + 5 == 19.
 *
 * - [[2,3,5,7,7],[7],[5]] with the sum of the values 7 + 7 + 5 == 19.
 *
 * The minimum possible sum of the values is 17.
 *
 * Example 3:
 *
 * Input: nums = [1,2,3,4], andValues = [2]
 *
 * Output: -1
 *
 * Explanation:
 *
 * The bitwise AND of the entire array nums is 0. As there is no possible way to divide nums into a single
 * subarray to have the bitwise AND of elements 2, return -1.
 *
 * Constraints:
 *
 * - 1 <= n == nums.length <= 10^4
 *
 * - 1 <= m == andValues.length <= min(n, 10)
 *
 * - 1 <= nums[i] < 10^5
 *
 * - 0 <= andValues[j] < 10^5
 */
public class Solution3117_MinimumSumOfValuesByDividingArray {
    public int minimumValueSum(int[] nums, int[] andValues) {
        int n = nums.length;
        int m = andValues.length;

        final int INF = Integer.MAX_VALUE / 2;

        // prev[i] = minimum cost to divide first i elements
        // into (j-1) groups
        int[] prev = new int[n + 1];
        Arrays.fill(prev, INF);
        prev[0] = 0;

        for (int j = 1; j <= m; j++) {

            int[] cur = new int[n + 1];
            Arrays.fill(cur, INF);

            /*
             * Each state:
             * andVal = AND of a subarray ending at current index
             * cost   = minimum cost before that subarray started
             */
            int[] oldAnd = new int[32];
            int[] oldCost = new int[32];
            int oldSize = 0;

            for (int i = 0; i < n; i++) {

                int[] newAnd = new int[32];
                int[] newCost = new int[32];
                int newSize = 0;

                // Start a new subarray at i
                if (prev[i] != INF) {
                    newAnd[newSize] = nums[i];
                    newCost[newSize] = prev[i];
                    newSize++;
                }

                // Extend all previous subarrays
                for (int k = 0; k < oldSize; k++) {

                    int value = oldAnd[k] & nums[i];
                    int cost = oldCost[k];

                    // Merge equal consecutive AND values
                    if (newSize > 0 &&
                        newAnd[newSize - 1] == value) {

                        newCost[newSize - 1] =
                            Math.min(newCost[newSize - 1], cost);

                    } else {
                        newAnd[newSize] = value;
                        newCost[newSize] = cost;
                        newSize++;
                    }
                }

                // If this subarray's AND matches andValues[j - 1]
                for (int k = 0; k < newSize; k++) {

                    if (newAnd[k] == andValues[j - 1]) {
                        cur[i + 1] = Math.min(
                            cur[i + 1],
                            newCost[k] + nums[i]
                        );
                    }
                }

                // Move current states to old states
                System.arraycopy(newAnd, 0, oldAnd, 0, newSize);
                System.arraycopy(newCost, 0, oldCost, 0, newSize);
                oldSize = newSize;
            }

            prev = cur;
        }

        return prev[n] == INF ? -1 : prev[n];
    }
}
