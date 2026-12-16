package leetcode.arrays.lc_3282_reach_end_of_array_with_max_score.java;

// Problem: Reach End of Array With Max Score
// Approach 1/1: Starter Template
// Source: https://leetcode.com/problems/reach-end-of-array-with-max-score/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3282 - Reach End of Array With Max Score (Medium)
 *
 * You are given an integer array nums of length n.
 *
 * Your goal is to start at index 0 and reach index n - 1. You can only jump to indices greater than your
 * current index.
 *
 * The score for a jump from index i to index j is calculated as (j - i) * nums[i].
 *
 * Return the maximum possible total score by the time you reach the last index.
 *
 * Example 1:
 *
 * Input: nums = [1,3,1,5]
 *
 * Output: 7
 *
 * Explanation:
 *
 * First, jump to index 1 and then jump to the last index. The final score is 1 * 1 + 2 * 3 = 7.
 *
 * Example 2:
 *
 * Input: nums = [4,3,1,3,2]
 *
 * Output: 16
 *
 * Explanation:
 *
 * Jump directly to the last index. The final score is 4 * 4 = 16.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - 1 <= nums[i] <= 10^5
 */
public class Solution3282_ReachEndOfArrayWithMaxScore {
    public long findMaximumScore(List<Integer> nums) {
        
    }
}
