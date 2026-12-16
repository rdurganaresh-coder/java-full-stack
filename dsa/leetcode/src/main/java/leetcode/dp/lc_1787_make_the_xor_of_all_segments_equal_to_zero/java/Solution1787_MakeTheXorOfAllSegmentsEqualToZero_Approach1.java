package leetcode.dp.lc_1787_make_the_xor_of_all_segments_equal_to_zero.java;

// Problem: Make the XOR of All Segments Equal to Zero
// Approach 1/2: 1787. Make the XOR of All Segments Equal to Zero solution, Beats 💯% 📈
// Source: https://leetcode.com/problems/make-the-xor-of-all-segments-equal-to-zero/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1787 - Make the XOR of All Segments Equal to Zero (Hard)
 *
 * You are given an array nums and an integer k. The XOR of a segment [left, right] where left <= right is
 * the XOR of all the elements with indices between left and right, inclusive: nums[left] XOR nums[left+1]
 * XOR ... XOR nums[right].
 *
 * Return the minimum number of elements to change in the array such that the XOR of all segments of size k
 * is equal to zero.
 *
 * Example 1:
 *
 * Input: nums = [1,2,0,3,0], k = 1
 * Output: 3
 * Explanation: Modify the array from [1,2,0,3,0] to from [0,0,0,0,0].
 *
 * Example 2:
 *
 * Input: nums = [3,4,5,2,1,7,3,4,7], k = 3
 * Output: 3
 * Explanation: Modify the array from [3,4,5,2,1,7,3,4,7] to [3,4,7,3,4,7,3,4,7].
 *
 * Example 3:
 *
 * Input: nums = [1,2,4,1,2,5,1,2,6], k = 3
 * Output: 3
 * Explanation: Modify the array from [1,2,4,1,2,5,1,2,6] to [1,2,3,1,2,3,1,2,3].
 *
 * Constraints:
 *
 * - 1 <= k <= nums.length <= 2000
 *
 * - 0 <= nums[i] < 2^10
 */
public class Solution1787_MakeTheXorOfAllSegmentsEqualToZero_Approach1 {
    public int minChanges(int[] nums, int k) {

        int n = nums.length;
        int MAX = 1024;
        int INF = 1_000_000_000;
        int[][] freq = new int[k][MAX];
        int[] size = new int[k];

        for (int i = 0; i < n; i++) {
            int group = i % k;
            freq[group][nums[i]]++;
            size[group]++;
        }
        int[] dp = new int[MAX];
        Arrays.fill(dp, INF);
        dp[0] = 0;
        for (int group = 0; group < k; group++) {
            int[] next = new int[MAX];
            int minPrevious = INF;
            for (int x : dp)
                minPrevious = Math.min(minPrevious, x);
            Arrays.fill(
                    next,
                    minPrevious + size[group]);

            for (int value = 0; value < MAX; value++) {
                int count = freq[group][value];
                if (count == 0)
                    continue;
                int changeCost = size[group] - count;
                for (int xor = 0; xor < MAX; xor++) {
                    if (dp[xor] == INF)
                        continue;
                    int newXor = xor ^ value;
                    next[newXor] = Math.min(
                            next[newXor],
                            dp[xor] + changeCost);
                }
            }
            dp = next;
        }
        return dp[0];
    }
}
