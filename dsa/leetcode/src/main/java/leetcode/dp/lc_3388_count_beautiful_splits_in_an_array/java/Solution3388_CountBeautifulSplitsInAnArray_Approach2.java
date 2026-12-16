package leetcode.dp.lc_3388_count_beautiful_splits_in_an_array.java;

// Problem: Count Beautiful Splits in an Array
// Approach 2/3: Count Beautiful Splits in an Array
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
public class Solution3388_CountBeautifulSplitsInAnArray_Approach2 {
    public int beautifulSplits(int[] nums) {
        int n = nums.length;
        long[] hash = new long[n + 1];
        long[] power = new long[n + 1];
        int base = 101;
        int mod = 1_000_000_007;

        power[0] = 1;
        for (int i = 0; i < n; i++) {
            hash[i + 1] = (hash[i] * base + nums[i]) % mod;
            power[i + 1] = (power[i] * base) % mod;
        }

        int count = 0;
        for (int i = 1; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                int len1 = i;
                int len2 = j - i;
                int len3 = n - j;

                if (len1 <= len2 && equal(hash, power, 0, i, i, i + len1, mod)) {
                    count++;
                } else if (len2 <= len3 && equal(hash, power, i, j, j, j + len2, mod)) {
                    count++;
                }
            }
        }

        return count;
    }

    private boolean equal(long[] hash, long[] power, int l1, int r1, int l2, int r2, int mod) {
        long h1 = ((hash[r1] - hash[l1] * power[r1 - l1]) % mod + mod) % mod;
        long h2 = ((hash[r2] - hash[l2] * power[r2 - l2]) % mod + mod) % mod;
        return h1 == h2;
    }
}
