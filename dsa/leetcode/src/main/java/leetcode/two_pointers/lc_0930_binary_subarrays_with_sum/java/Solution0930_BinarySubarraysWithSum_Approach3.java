package leetcode.two_pointers.lc_0930_binary_subarrays_with_sum.java;

// Problem: Binary Subarrays With Sum
// Approach 3/3: Official Editorial #3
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
public class Solution0930_BinarySubarraysWithSum_Approach3 {
    public int numSubarraysWithSum(int[] nums, int goal) {
        int start = 0;
        int prefixZeros = 0;
        int currentSum = 0;
        int totalCount = 0;

        // Loop through the array using end pointer
        for (int end = 0; end < nums.length; end++) {
            // Add current element to the sum
            currentSum += nums[end];
            
            // Slide the window while condition is met
            while (start < end && (nums[start] == 0 || currentSum > goal)) {
                if (nums[start] == 1) {
                    prefixZeros = 0;
                } else {
                    prefixZeros++;
                }
                
                currentSum -= nums[start];
                start++;
            }
            
            // Count subarrays when window sum matches the goal
            if (currentSum == goal) {
                totalCount += 1 + prefixZeros;
            }
        }
        
        return totalCount;
    }
}
