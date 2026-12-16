package leetcode.arrays.lc_1224_maximum_equal_frequency.java;

// Problem: Maximum Equal Frequency
// Approach 1/2: Java with buckets
// Source: https://leetcode.com/problems/maximum-equal-frequency/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1224 - Maximum Equal Frequency (Hard)
 *
 * Given an array nums of positive integers, return the longest possible length of an array prefix of nums,
 * such that it is possible to remove exactly one element from this prefix so that every number that has
 * appeared in it will have the same number of occurrences.
 *
 * If after removing one element there are no remaining elements, it's still considered that every appeared
 * number has the same number of ocurrences (0).
 *
 * Example 1:
 *
 * Input: nums = [2,2,1,1,5,3,3,5]
 * Output: 7
 * Explanation: For the subarray [2,2,1,1,5,3,3] of length 7, if we remove nums[4] = 5, we will get
 * [2,2,1,1,3,3], so that each number will appear exactly twice.
 *
 * Example 2:
 *
 * Input: nums = [1,1,1,2,2,2,3,3,3,4,4,4,5]
 * Output: 13
 *
 * Constraints:
 *
 * - 2 <= nums.length <= 10^5
 *
 * - 1 <= nums[i] <= 10^5
 */
public class Solution1224_MaximumEqualFrequency_Approach1 {
    public int maxEqualFreq(int[] nums) {
        Map<Integer, Integer> freqMap = new HashMap<>();
        int[] freqBuckets = new int[nums.length + 1];
        int ans = 0;
        int maxFreq = 0;

        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            int freq = freqMap.getOrDefault(num, 0) + 1;
            freqBuckets[freq - 1]--;
            freqBuckets[freq]++;
            freqMap.put(num, freq);
            maxFreq = Math.max(maxFreq, freq);

            if (maxFreq == 1 || // <-- Case 1: All nums have frequency of 1
                freqBuckets[1] == 1 && freqBuckets[maxFreq] * maxFreq + 1 == i + 1 || // <-- Case 2: One num has frequency of 1. All other nums have frequency of maxFreq
                freqBuckets[maxFreq] == 1 && freqBuckets[maxFreq - 1] * (maxFreq - 1) + maxFreq == i + 1) // <-- Case 3: One num has frequency of maxFreq. All other nums have frequency of maxFreq - 1
                {
                    ans = i + 1;
                }
        }
        return ans;
    }
}
