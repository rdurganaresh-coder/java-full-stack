package leetcode.arrays.lc_1546_maximum_number_of_non_overlapping_subarrays_with_sum_equals_ta.java;

// Problem: Maximum Number of Non-Overlapping Subarrays With Sum Equals Target
// Approach 2/2: Variation of Subarray sum equal to Target (Optimized O(n))
// Source: https://leetcode.com/problems/maximum-number-of-non-overlapping-subarrays-with-sum-equals-target/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1546 - Maximum Number of Non-Overlapping Subarrays With Sum Equals Target (Medium)
 *
 * Given an array nums and an integer target, return the maximum number of non-empty non-overlapping
 * subarrays such that the sum of values in each subarray is equal to target.
 *
 * Example 1:
 *
 * Input: nums = [1,1,1,1,1], target = 2
 * Output: 2
 * Explanation: There are 2 non-overlapping subarrays [1,1,1,1,1] with sum equals to target(2).
 *
 * Example 2:
 *
 * Input: nums = [-1,3,5,1,4,2,-9], target = 6
 * Output: 2
 * Explanation: There are 3 subarrays with sum equal to 6.
 * ([5,1], [4,2], [3,5,1,4,2,-9]) but only the first 2 are non-overlapping.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - -10^4 <= nums[i] <= 10^4
 *
 * - 0 <= target <= 10^6
 */
public class Solution1546_MaximumNumberOfNonOverlappingSubarraysWithSumEqualsTarget_Approach2 {
    public int maxNonOverlapping(int[] nums, int target) {
        HashMap<Integer, Integer> h = new HashMap();
        h.put(0, -1);

        int res = 0;
        int currSum = 0;
        int lastIndex = -2;
        for(int i = 0; i < nums.length; i++) {
            currSum += nums[i];
             
            if(h.containsKey(currSum-target) && h.get(currSum-target) >= lastIndex) {
               
                res++;
                lastIndex = i;
               
            } 
            h.put(currSum, i);   
        }
        return res; 
    }
}
