package leetcode.math_bits.lc_2348_number_of_zero_filled_subarrays.java;

// Problem: Number of Zero-Filled Subarrays
// Approach 2/3: From 34% to 99% || Images and Hints ||  Java, C++ 🚀
// Source: https://leetcode.com/problems/number-of-zero-filled-subarrays/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2348 - Number of Zero-Filled Subarrays (Medium)
 *
 * Given an integer array nums, return the number of subarrays filled with 0.
 *
 * A subarray is a contiguous non-empty sequence of elements within an array.
 *
 * Example 1:
 *
 * Input: nums = [1,3,0,0,2,0,0,4]
 * Output: 6
 * Explanation:
 * There are 4 occurrences of [0] as a subarray.
 * There are 2 occurrences of [0,0] as a subarray.
 * There is no occurrence of a subarray with a size more than 2 filled with 0. Therefore, we return 6.
 *
 * Example 2:
 *
 * Input: nums = [0,0,0,2,0,0]
 * Output: 9
 * Explanation:
 * There are 5 occurrences of [0] as a subarray.
 * There are 3 occurrences of [0,0] as a subarray.
 * There is 1 occurrence of [0,0,0] as a subarray.
 * There is no occurrence of a subarray with a size more than 3 filled with 0. Therefore, we return 9.
 *
 * Example 3:
 *
 * Input: nums = [2,10,2019]
 * Output: 0
 * Explanation: There is no subarray filled with 0. Therefore, we return 0.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - -10^9 <= nums[i] <= 10^9
 */
public class Solution2348_NumberOfZeroFilledSubarrays_Approach2 {
    /**
     * Time Complexity: O(n) where n is the length of the nums array
     * - We iterate through the array once, performing constant time operations at each step
     * 
     * Space Complexity: O(1)
     * - We only use a constant amount of extra space (two variables) regardless of input size
     * - No additional data structures that scale with input
     */
    public long zeroFilledSubarray(int[] nums) {
        long contCount = 0;    // Count of continuous zeros in current sequence
        long subarrays = 0;    // Total count of zero-filled subarrays
        
        for(int i = 0; i < nums.length; i++) {
            if(nums[i] == 0) {
                contCount++;   // Increment count of continuous zeros
            }
            else {
                // Calculate number of zero-filled subarrays for current sequence
                // For a sequence of length n, number of subarrays is n*(n+1)/2
                subarrays += (contCount * (contCount + 1) / 2);
                contCount = 0; // Reset continuous count
            }
        }
        
        // Handle the case where array ends with zeros
        if(contCount > 0) {
            subarrays += (contCount * (contCount + 1) / 2);
        }
        
        return subarrays;
    }
}
