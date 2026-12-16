package leetcode.dp.lc_3388_count_beautiful_splits_in_an_array.java;

// Problem: Count Beautiful Splits in an Array
// Approach 1/3: easy solution with obvious intuition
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
public class Solution3388_CountBeautifulSplitsInAnArray_Approach1 {
    public int beautifulSplits(int[] nums) {
        int n = nums.length;
        if(n < 3) return 0;
        long b = 31;
        long MOD = (long)1e9 + 7;
        long[] h = new long[n+1];
        long[] p = new long[n+1];
        p[0] = 1;

        for(int i = 0; i < n; i++) {
            h[i+1] = (((h[i] * b) % MOD) + nums[i]) % MOD;
            p[i+1] = (p[i] * b) % MOD;
        }

        int cnt = 0;
        for(int i = 1; i < n-1; i++) {
            for(int j = i+1; j < n; j++) {
                boolean isPrefix = false;

                if(isSameHash(h, p, MOD, 0, i, i, j)) isPrefix = true;
                if(!isPrefix && isSameHash(h, p, MOD, i, j, j, n)) isPrefix = true;
                if(isPrefix) cnt++;
            }
        }

        return cnt;
    }

    private boolean isSameHash(long[] h, long[] p, long MOD, int start1, 
    int end1, int start2, int end2) {
        int len1 = end1 - start1;
        int len2 = end2 - start2;
        if(len1 > len2) return false;

        long h1 = (h[end1] - (h[start1] * p[end1 - start1]) % MOD) % MOD;
        if(h1 < 0) h1 += MOD;
        long h2 = (h[start2 + len1] - (h[start2] * p[len1]) % MOD) % MOD;
        if(h2 < 0) h2 += MOD;

        return h1 == h2;
    }
}
