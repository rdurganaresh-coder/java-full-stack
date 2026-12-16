package leetcode.two_pointers.lc_1984_minimum_difference_between_highest_and_lowest_of_k_scores.java;

// Problem: Minimum Difference Between Highest and Lowest of K Scores
// Approach 3/3: (radix) sort then sliding window -> 1-liner|beats 100%
// Source: https://leetcode.com/problems/minimum-difference-between-highest-and-lowest-of-k-scores/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1984 - Minimum Difference Between Highest and Lowest of K Scores (Easy)
 *
 * You are given a 0-indexed integer array nums, where nums[i] represents the score of the i^th student. You
 * are also given an integer k.
 *
 * Pick the scores of any k students from the array so that the difference between the highest and the
 * lowest of the k scores is minimized.
 *
 * Return the minimum possible difference.
 *
 * Example 1:
 *
 * Input: nums = [90], k = 1
 * Output: 0
 * Explanation: There is one way to pick score(s) of one student:
 * - [90]. The difference between the highest and lowest score is 90 - 90 = 0.
 * The minimum possible difference is 0.
 *
 * Example 2:
 *
 * Input: nums = [9,4,1,7], k = 2
 * Output: 2
 * Explanation: There are six ways to pick score(s) of two students:
 * - [9,4,1,7]. The difference between the highest and lowest score is 9 - 4 = 5.
 * - [9,4,1,7]. The difference between the highest and lowest score is 9 - 1 = 8.
 * - [9,4,1,7]. The difference between the highest and lowest score is 9 - 7 = 2.
 * - [9,4,1,7]. The difference between the highest and lowest score is 4 - 1 = 3.
 * - [9,4,1,7]. The difference between the highest and lowest score is 7 - 4 = 3.
 * - [9,4,1,7]. The difference between the highest and lowest score is 7 - 1 = 6.
 * The minimum possible difference is 2.
 *
 * Constraints:
 *
 * - 1 <= k <= nums.length <= 1000
 *
 * - 0 <= nums[i] <= 10^5
 */
public class Solution1984_MinimumDifferenceBetweenHighestAndLowestOfKScores_Approach3 {
    static public int minimumDifference(int[] nums, int k) {
        final int n=nums.length;
        if (k==1) return 0;
        Arrays.sort(nums);
        int diff=Integer.MAX_VALUE;
        for(int l=0, r=k-1; r<n; ){
            diff=Math.min(diff, nums[r++]-nums[l++]);
        }
        return diff;
    }
}
