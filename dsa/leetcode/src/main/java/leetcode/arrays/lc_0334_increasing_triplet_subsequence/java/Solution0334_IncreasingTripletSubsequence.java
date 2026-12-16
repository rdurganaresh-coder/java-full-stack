package leetcode.arrays.lc_0334_increasing_triplet_subsequence.java;

// Problem: Increasing Triplet Subsequence
// Approach 1/1: ✅ Beats 100% | |  Easy to understand ✅
// Source: https://leetcode.com/problems/increasing-triplet-subsequence/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #334 - Increasing Triplet Subsequence (Medium)
 *
 * You are given an integer array nums.
 *
 * Return true if there exists a triple of indices (i, j, k) such that i < j < k and nums[i] < nums[j] <
 * nums[k]. If no such indices exists, return false.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3,4,5]
 * Output: true
 * Explanation: Any triplet where i < j < k is valid.
 *
 * Example 2:
 *
 * Input: nums = [5,4,3,2,1]
 * Output: false
 * Explanation: No triplet exists.
 *
 * Example 3:
 *
 * Input: nums = [2,1,5,0,4,6]
 * Output: true
 * Explanation: One of the valid triplet is (1, 4, 5), because nums[1] == 1 < nums[4] == 4 < nums[5] == 6.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 5 * 10^5
 *
 * - -2^31 <= nums[i] <= 2^31 - 1
 *
 * Follow up: Could you implement a solution that runs in O(n) time complexity and O(1) space complexity?
 */
public class Solution0334_IncreasingTripletSubsequence {
    public boolean increasingTriplet(int[] nums) {
        int first = Integer.MAX_VALUE, second = Integer.MAX_VALUE;
        for (int n : nums) {
            if (n <= first) {
                first = n;
            } else if (n <= second) {
                second = n;
            } else {
                return true;
            }
        }
        return false;
    }
}
