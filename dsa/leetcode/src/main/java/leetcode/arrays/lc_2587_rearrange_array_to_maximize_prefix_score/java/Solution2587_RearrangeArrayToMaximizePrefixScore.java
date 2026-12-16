package leetcode.arrays.lc_2587_rearrange_array_to_maximize_prefix_score.java;

// Problem: Rearrange Array to Maximize Prefix Score
// Approach 1/1: Java Beats 100%/93% Highly/Micro-Optimized Solution
// Source: https://leetcode.com/problems/rearrange-array-to-maximize-prefix-score/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2587 - Rearrange Array to Maximize Prefix Score (Medium)
 *
 * You are given a 0-indexed integer array nums. You can rearrange the elements of nums to any order
 * (including the given order).
 *
 * Let prefix be the array containing the prefix sums of nums after rearranging it. In other words,
 * prefix[i] is the sum of the elements from 0 to i in nums after rearranging it. The score of nums is the
 * number of positive integers in the array prefix.
 *
 * Return the maximum score you can achieve.
 *
 * Example 1:
 *
 * Input: nums = [2,-1,0,1,-3,3,-3]
 * Output: 6
 * Explanation: We can rearrange the array into nums = [2,3,1,-1,-3,0,-3].
 * prefix = [2,5,6,5,2,2,-1], so the score is 6.
 * It can be shown that 6 is the maximum score we can obtain.
 *
 * Example 2:
 *
 * Input: nums = [-2,-3,0]
 * Output: 0
 * Explanation: Any rearrangement of the array will result in a score of 0.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - -10^6 <= nums[i] <= 10^6
 */
public class Solution2587_RearrangeArrayToMaximizePrefixScore {
    public int maxScore(int[] nums) {
        long sum = 0;
        int positives = 0, zeroes = 0, negatives = 0;

        for (int num : nums) {
            if (num > 0) {
                sum += num;
                positives++;
            } else if (num == 0) {
                zeroes++;
            } else {
                negatives++;
            }
        }

        if (positives <= 0) return 0;

        int[] negativeArr = new int[negatives];
        int k = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < 0) {
                negativeArr[k] = nums[i];
                k++;
            }
        }
        int score = zeroes + positives;
        Arrays.sort(negativeArr);

        for (int i = negativeArr.length - 1; i >= 0; i--) {
            sum += negativeArr[i];
            if (sum <= 0) break;
            score++;
        }
        return score;
    }
}
