package leetcode.dp.lc_3388_count_beautiful_splits_in_an_array.java;

// Problem: Count Beautiful Splits in an Array
// Approach 3/3: CODE WITH RAHUL (PROVIDE SIMPLE SOLUTION✅)
// Source: https://leetcode.com/problems/count-beautiful-splits-in-an-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3388 - Count Beautiful Splits in an Array (Medium)
 *
 * You are given an array nums.
 *
 * A split of an array nums is beautiful if:
 *
 * - The array nums is split into three subarrays: nums1, nums2, and nums3, such that nums can be formed by
 * concatenating nums1, nums2, and nums3 in that order.
 *
 * - The subarray nums1 is a prefix of nums2 OR nums2 is a prefix of nums3.
 *
 * Return the number of ways you can make this split.
 *
 * Example 1:
 *
 * Input: nums = [1,1,2,1]
 *
 * Output: 2
 *
 * Explanation:
 *
 * The beautiful splits are:
 *
 * - A split with nums1 = [1], nums2 = [1,2], nums3 = [1].
 *
 * - A split with nums1 = [1], nums2 = [1], nums3 = [2,1].
 *
 * Example 2:
 *
 * Input: nums = [1,2,3,4]
 *
 * Output: 0
 *
 * Explanation:
 *
 * There are 0 beautiful splits.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 5000
 *
 * - 0 <= nums[i] <= 50
 */
public class Solution3388_CountBeautifulSplitsInAnArray_Approach3 {
    public int beautifulSplits(int[] nums) {
        final int n = nums.length;
        final int[][] rd = new int[n][n];
        for(int i=n-2;i>=0;--i){
            for(int j=i+1;j<n;++j){
                if(nums[i] == nums[j]){
                    rd[i][j] = 1 + (j > i+1 && j+1 < n ? rd[i+1][j+1] : 0);
                }
            }
        }
        int res = 0;
        for(int i=n-2;i>0;--i) {
            for(int j=i+1;j<n;++j) {
                final boolean f = j-i >= i && rd[0][i] >= i;
                final boolean f2 = j-i <= n-j && rd[i][j] >= j-i;
                if(f || f2){
                    res++;
                }
            }
        }
        return res;
    }
}
