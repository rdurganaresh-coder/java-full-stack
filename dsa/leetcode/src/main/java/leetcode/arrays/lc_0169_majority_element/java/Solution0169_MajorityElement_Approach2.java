package leetcode.arrays.lc_0169_majority_element.java;

// Problem: Majority Element
// Approach 2/2: NeetCode Optimal Java
// Source: https://leetcode.com/problems/majority-element/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #169 - Majority Element (Easy)
 *
 * Given an array nums of size n, return the majority element.
 *
 * The majority element is the element that appears more than n / 2 times. You may assume that the majority
 * element always exists in the array.
 *
 * Example 1:
 *
 * Input: nums = [3,2,3]
 * Output: 3
 *
 * Example 2:
 *
 * Input: nums = [2,2,1,1,1,2,2]
 * Output: 2
 *
 * Constraints:
 *
 * - n == nums.length
 *
 * - 1 <= n <= 5 * 10^4
 *
 * - -10^9 <= nums[i] <= 10^9
 *
 * - The input is generated such that a majority element will exist in the array.
 *
 * Follow-up: Could you solve the problem in linear time and in O(1) space?
 */
public class Solution0169_MajorityElement_Approach2 {
    public int majorityElement(int[] nums) {
        int res = 0, count = 0;
        
        for(int n: nums) {
            if(count == 0)
                res = n;
            count += (n == res? 1: -1);
        }
        
        return res;
    }
}
