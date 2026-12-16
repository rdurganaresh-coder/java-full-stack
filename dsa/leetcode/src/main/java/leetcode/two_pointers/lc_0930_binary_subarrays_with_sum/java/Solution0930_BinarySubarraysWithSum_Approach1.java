package leetcode.two_pointers.lc_0930_binary_subarrays_with_sum.java;

// Problem: Binary Subarrays With Sum
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/binary-subarrays-with-sum/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #930 - Binary Subarrays With Sum (Medium)
 *
 * Given a binary array nums and an integer goal, return the number of non-empty subarrays with a sum goal.
 *
 * A subarray is a contiguous part of the array.
 *
 * Example 1:
 *
 * Input: nums = [1,0,1,0,1], goal = 2
 * Output: 4
 * Explanation: The 4 subarrays are bolded and underlined below:
 * [1,0,1,0,1]
 * [1,0,1,0,1]
 * [1,0,1,0,1]
 * [1,0,1,0,1]
 *
 * Example 2:
 *
 * Input: nums = [0,0,0,0,0], goal = 0
 * Output: 15
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 3 * 10^4
 *
 * - nums[i] is either 0 or 1.
 *
 * - 0 <= goal <= nums.length
 */
public class Solution0930_BinarySubarraysWithSum_Approach1 {
    public int numSubarraysWithSum(int[] nums, int goal) {
        int totalCount = 0;
        int currentSum = 0;
        // {prefix: number of occurrence}
        Map<Integer, Integer> freq = new HashMap<>(); // To store the frequency of prefix sums

        for (int num : nums) {
            currentSum += num;
            if (currentSum == goal){
                totalCount++;
            }

            // Check if there is any prefix sum that can be subtracted from the current sum to get the desired goal
            if (freq.containsKey(currentSum - goal)){
                totalCount += freq.get(currentSum - goal);
            }

            freq.put(currentSum, freq.getOrDefault(currentSum, 0) + 1);
        }

        return totalCount;
    }
}
