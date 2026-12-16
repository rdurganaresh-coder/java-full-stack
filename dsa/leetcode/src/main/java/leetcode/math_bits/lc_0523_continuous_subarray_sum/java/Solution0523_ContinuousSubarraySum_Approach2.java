package leetcode.math_bits.lc_0523_continuous_subarray_sum.java;

// Problem: Continuous Subarray Sum
// Approach 2/2: NeetCode Optimal Java
// Source: https://leetcode.com/problems/continuous-subarray-sum/

import java.util.*;

//We are basically storing sum%k and storing it in the hashmap and checking it.
//Math logic is that the overall sum will get cancelled out because of modulo

/**
 * [PROBLEM STATEMENT]
 * #523 - Continuous Subarray Sum (Medium)
 *
 * Given an integer array nums and an integer k, return true if nums has a good subarray or false otherwise.
 *
 * A good subarray is a subarray where:
 *
 * - its length is at least two, and
 *
 * - the sum of the elements of the subarray is a multiple of k.
 *
 * Note that:
 *
 * - A subarray is a contiguous part of the array.
 *
 * - An integer x is a multiple of k if there exists an integer n such that x = n * k. 0 is always a
 * multiple of k.
 *
 * Example 1:
 *
 * Input: nums = [23,2,4,6,7], k = 6
 * Output: true
 * Explanation: [2, 4] is a continuous subarray of size 2 whose elements sum up to 6.
 *
 * Example 2:
 *
 * Input: nums = [23,2,6,4,7], k = 6
 * Output: true
 * Explanation: [23, 2, 6, 4, 7] is an continuous subarray of size 5 whose elements sum up to 42.
 * 42 is a multiple of 6 because 42 = 7 * 6 and 7 is an integer.
 *
 * Example 3:
 *
 * Input: nums = [23,2,6,4,7], k = 13
 * Output: false
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - 0 <= nums[i] <= 10^9
 *
 * - 0 <= sum(nums[i]) <= 2^31 - 1
 *
 * - 1 <= k <= 2^31 - 1
 */
public class Solution0523_ContinuousSubarraySum_Approach2 {
    public boolean checkSubarraySum(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);
        int sum = 0;
        for (int i = 0; i<nums.length; i++) {
            sum += nums[i];
            int rem = sum%k;
            if (map.containsKey(rem)) 
                if (i - map.get(rem)>=2) 
                    return true;
            if (!map.containsKey(rem)) 
                map.put(rem, i);
        }
        return false;
    }
}
