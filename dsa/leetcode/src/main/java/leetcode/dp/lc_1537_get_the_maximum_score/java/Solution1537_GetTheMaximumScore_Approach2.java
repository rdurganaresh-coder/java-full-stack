package leetcode.dp.lc_1537_get_the_maximum_score.java;

// Problem: Get the Maximum Score
// Approach 2/3: Get the Maximum Score - Simple Solution 🧊
// Source: https://leetcode.com/problems/get-the-maximum-score/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1537 - Get the Maximum Score (Hard)
 *
 * You are given two sorted arrays of distinct integers nums1 and nums2.
 *
 * A valid path is defined as follows:
 *
 * - Choose array nums1 or nums2 to traverse (from index-0).
 *
 * - Traverse the current array from left to right.
 *
 * - If you are reading any value that is present in nums1 and nums2 you are allowed to change your path to
 * the other array. (Only one repeated value is considered in the valid path).
 *
 * The score is defined as the sum of unique values in a valid path.
 *
 * Return the maximum score you can obtain of all possible valid paths. Since the answer may be too large,
 * return it modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: nums1 = [2,4,5,8,10], nums2 = [4,6,8,9]
 * Output: 30
 * Explanation: Valid paths:
 * [2,4,5,8,10], [2,4,5,8,9], [2,4,6,8,9], [2,4,6,8,10],  (starting from nums1)
 * [4,6,8,9], [4,5,8,10], [4,5,8,9], [4,6,8,10]    (starting from nums2)
 * The maximum is obtained with the path in green [2,4,6,8,10].
 *
 * Example 2:
 *
 * Input: nums1 = [1,3,5,7,9], nums2 = [3,5,100]
 * Output: 109
 * Explanation: Maximum sum is obtained with the path [1,3,5,100].
 *
 * Example 3:
 *
 * Input: nums1 = [1,2,3,4,5], nums2 = [6,7,8,9,10]
 * Output: 40
 * Explanation: There are no common elements between nums1 and nums2.
 * Maximum sum is obtained with the path [6,7,8,9,10].
 *
 * Constraints:
 *
 * - 1 <= nums1.length, nums2.length <= 10^5
 *
 * - 1 <= nums1[i], nums2[i] <= 10^7
 *
 * - nums1 and nums2 are strictly increasing.
 */
public class Solution1537_GetTheMaximumScore_Approach2 {
    public int maxSum(int[] nums1, int[] nums2) {
        long[] prefixSum1 = new long[nums1.length + 1];
        prefixSum1[0] = 0;

        long[] prefixSum2 = new long[nums2.length + 1];
        prefixSum2[0] = 0;

        Fb(prefixSum1, nums1);
        Fb(prefixSum2, nums2);

        int si1 = 0;
        int si2 = 0;

        int ei1 = 0;
        int ei2 = 0;

        long sum = 0;
        while(ei1 < nums1.length && ei2 < nums2.length) {
            if(nums1[ei1] < nums2[ei2]) {
                ei1++;
            }
            else if(nums1[ei1] > nums2[ei2]) {
                ei2++;
            }
            else {
                long sum1 = prefixSum1[ei1 + 1] - prefixSum1[si1];
                long sum2 = prefixSum2[ei2 + 1] - prefixSum2[si2];

                sum += Math.max(sum1, sum2);
                ei1++;
                ei2++;

                si1 = ei1;
                si2 = ei2;
            }
        }

        long sum1 = prefixSum1[prefixSum1.length - 1] - prefixSum1[si1];
        long sum2 = prefixSum2[prefixSum2.length - 1] - prefixSum2[si2];

        sum += Math.max(sum1, sum2);
        return (int) (sum % 1000_000_007);
    }

    public void Fb(long[] nums, int[] arr) {
        for(int i = 1; i < nums.length; i++) {
            nums[i] = nums[i - 1] + arr[i - 1];
        }   
    }
}
