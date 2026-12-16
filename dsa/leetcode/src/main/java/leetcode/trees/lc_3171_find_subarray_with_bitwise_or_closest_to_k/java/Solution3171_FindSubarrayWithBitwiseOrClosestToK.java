package leetcode.trees.lc_3171_find_subarray_with_bitwise_or_closest_to_k.java;

// Problem: Find Subarray With Bitwise OR Closest to K
// Approach 1/1: Find Subarray With Bitwise OR Closest to K
// Source: https://leetcode.com/problems/find-subarray-with-bitwise-or-closest-to-k/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3171 - Find Subarray With Bitwise OR Closest to K (Hard)
 *
 * You are given an array nums and an integer k. You need to find a subarray of nums such that the absolute
 * difference between k and the bitwise OR of the subarray elements is as small as possible. In other words,
 * select a subarray nums[l..r] such that |k - (nums[l] OR nums[l + 1] ... OR nums[r])| is minimum.
 *
 * Return the minimum possible value of the absolute difference.
 *
 * A subarray is a contiguous non-empty sequence of elements within an array.
 *
 * Example 1:
 *
 * Input: nums = [1,2,4,5], k = 3
 *
 * Output: 0
 *
 * Explanation:
 *
 * The subarray nums[0..1] has OR value 3, which gives the minimum absolute difference |3 - 3| = 0.
 *
 * Example 2:
 *
 * Input: nums = [1,3,1,3], k = 2
 *
 * Output: 1
 *
 * Explanation:
 *
 * The subarray nums[1..1] has OR value 3, which gives the minimum absolute difference |3 - 2| = 1.
 *
 * Example 3:
 *
 * Input: nums = [1], k = 10
 *
 * Output: 9
 *
 * Explanation:
 *
 * There is a single subarray with OR value 1, which gives the minimum absolute difference |10 - 1| = 9.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - 1 <= nums[i] <= 10^9
 *
 * - 1 <= k <= 10^9
 */
public class Solution3171_FindSubarrayWithBitwiseOrClosestToK {
    private void add(int x, int[] bit) {
        for(int i = 0; i < 32; i++)
            if(((x >> i) & 1) == 1) bit[i]++;
    }

    private void remove(int x, int[] bit) {
        for(int i = 0; i < 32; i++)
            if(((x >> i) & 1) == 1) bit[i]--;
    }

    private int getOr(int[] bit) {
        int val = 0;
        for(int i = 0; i < 32; i++)
            if(bit[i] > 0) val |= (1 << i);
        return val;
    }

    public int minimumDifference(int[] nums, int k) {
        int n = nums.length;
        int[] bit = new int[32];
        int j = 0, ans = Integer.MAX_VALUE;

        for(int i = 0; i < n; i++) {
            add(nums[i], bit);
            int currOr = getOr(bit);
            ans = Math.min(ans, Math.abs(currOr - k));

            while(j < i && currOr > k) {
                remove(nums[j], bit);
                currOr = getOr(bit);
                ans = Math.min(ans, Math.abs(currOr - k));
                j++;
            }
        }
        return ans;
    }
}
