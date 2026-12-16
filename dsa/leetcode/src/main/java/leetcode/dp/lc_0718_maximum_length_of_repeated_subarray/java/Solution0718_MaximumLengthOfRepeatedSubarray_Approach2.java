package leetcode.dp.lc_0718_maximum_length_of_repeated_subarray.java;

// Problem: Maximum Length of Repeated Subarray
// Approach 2/3: Official Editorial #2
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
public class Solution0718_MaximumLengthOfRepeatedSubarray_Approach2 {
    public boolean check(int length, int[] A, int[] B) {
        Set<String> seen = new HashSet();
        for (int i = 0; i + length <= A.length; ++i) {
            seen.add(Arrays.toString(Arrays.copyOfRange(A, i, i+length)));
        }
        for (int j = 0; j + length <= B.length; ++j) {
            if (seen.contains(Arrays.toString(Arrays.copyOfRange(B, j, j+length)))) {
                return true;
            }
        }
        return false;
    }

    public int findLength(int[] A, int[] B) {
        int lo = 0, hi = Math.min(A.length, B.length) + 1;
        while (lo < hi) {
            int mi = (lo + hi) / 2;
            if (check(mi, A, B)) {
                lo = mi + 1;
            }
            else hi = mi;
        }
        return lo - 1;
    }
}
