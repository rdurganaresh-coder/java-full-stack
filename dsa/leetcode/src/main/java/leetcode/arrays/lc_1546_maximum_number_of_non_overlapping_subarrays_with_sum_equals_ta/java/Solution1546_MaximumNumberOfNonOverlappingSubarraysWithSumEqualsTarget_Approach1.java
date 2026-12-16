package leetcode.arrays.lc_1546_maximum_number_of_non_overlapping_subarrays_with_sum_equals_ta.java;

// Problem: Maximum Number of Non-Overlapping Subarrays With Sum Equals Target
// Approach 1/2: Very Easy prefix sum + Hashmap solution !!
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
public class Solution1546_MaximumNumberOfNonOverlappingSubarraysWithSumEqualsTarget_Approach1 {
    public int maxNonOverlapping(int[] nums, int target) {
        int res =0;
        int r = -2;
        int sum = 0;
        HashMap<Integer,Integer> map = new HashMap<>();
        map.put(0,-1);
        for(int i=0;i<nums.length;i++){
            sum += nums[i];
            if(map.containsKey(sum-target) && r<=map.get(sum-target)){
                res++;
                r = i;
            }
            map.put(sum,i);
        }
        return res;
    }
}
