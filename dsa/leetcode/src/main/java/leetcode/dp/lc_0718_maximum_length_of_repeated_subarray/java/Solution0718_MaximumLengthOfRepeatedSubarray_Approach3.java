package leetcode.dp.lc_0718_maximum_length_of_repeated_subarray.java;

// Problem: Maximum Length of Repeated Subarray
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/maximum-length-of-repeated-subarray/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #718 - Maximum Length of Repeated Subarray (Medium)
 *
 * Given two integer arrays nums1 and nums2, return the maximum length of a subarray that appears in both arrays.
 *
 * Example 1:
 *
 * Input: nums1 = [1,2,3,2,1], nums2 = [3,2,1,4,7]
 * Output: 3
 * Explanation: The repeated subarray with maximum length is [3,2,1].
 *
 * Example 2:
 *
 * Input: nums1 = [0,0,0,0,0], nums2 = [0,0,0,0,0]
 * Output: 5
 * Explanation: The repeated subarray with maximum length is [0,0,0,0,0].
 *
 * Constraints:
 *
 * - 1 <= nums1.length, nums2.length <= 1000
 *
 * - 0 <= nums1[i], nums2[i] <= 100
 */
public class Solution0718_MaximumLengthOfRepeatedSubarray_Approach3 {
    public int findLength(int[] A, int[] B) {
        int ans = 0;
        int[][] memo = new int[A.length + 1][B.length + 1];
        for (int i = A.length - 1; i >= 0; --i) {
            for (int j = B.length - 1; j >= 0; --j) {
                if (A[i] == B[j]) {
                    memo[i][j] = memo[i+1][j+1] + 1;
                    if (ans < memo[i][j]) {
                        ans = memo[i][j];
                    }
                }
            }
        }
        return ans;
    }
}
