package leetcode.dp.lc_1537_get_the_maximum_score.java;

// Problem: Get the Maximum Score
// Approach 3/3: !00% beats || 4ms Runtime || O(1) Space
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
public class Solution1537_GetTheMaximumScore_Approach3 {
    public int maxSum(int[] arr1, int[] arr2) {
        int mod = 1_000_000_007;
        int n1=arr1.length, n2 = arr2.length;
        long sum1 = 0, sum2 = 0;
        long ans = 0;
        int i = 0,j = 0;
        // boolean match = false;
        while(i<n1 && j<n2){
            if(arr1[i] == arr2[j]){
                sum1 += arr1[i];
                sum2 += arr2[j];
                ans += sum1>sum2?sum1:sum2;
                i++;
                j++;
                sum1 = sum2 =0;
            }
            else if(arr1[i] > arr2[j]){
                sum2 += arr2[j];
                j++;
            }
            else{
                sum1 += arr1[i];
                i++;
            }
        }
        while(i<n1){
            sum1 += arr1[i++];
        }
        while(j<n2){
            sum2 += arr2[j++];
        }
        ans+=Math.max(sum1,sum2);
        return (int)(ans%mod);
    }
}
