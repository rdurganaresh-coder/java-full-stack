package leetcode.dp.lc_0718_maximum_length_of_repeated_subarray.java;

// Problem: Maximum Length of Repeated Subarray
// Approach 1/3: Official Editorial #1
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
public class Solution0718_MaximumLengthOfRepeatedSubarray_Approach1 {
    public int findLength(int[] A, int[] B) {
        int ans = 0;
        Map<Integer, ArrayList<Integer>> Bstarts = new HashMap();
        for (int j = 0; j < B.length; j++) {
            Bstarts.computeIfAbsent(B[j], x -> new ArrayList()).add(j);
        }

        for (int i = 0; i < A.length; i++) if (Bstarts.containsKey(A[i])) {
            for (int j: Bstarts.get(A[i])) {
                int k = 0;
                while (i+k < A.length && j+k < B.length && A[i+k] == B[j+k]) {
                    k++;
                }
                ans = Math.max(ans, k);
            }
        }
        return ans;
    }
}
