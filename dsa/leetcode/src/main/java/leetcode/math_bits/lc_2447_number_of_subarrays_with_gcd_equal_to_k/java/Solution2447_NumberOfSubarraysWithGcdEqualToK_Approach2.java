package leetcode.math_bits.lc_2447_number_of_subarrays_with_gcd_equal_to_k.java;

// Problem: Number of Subarrays With GCD Equal to K
// Approach 2/3: Java
// Source: https://leetcode.com/problems/number-of-subarrays-with-gcd-equal-to-k/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2447 - Number of Subarrays With GCD Equal to K (Medium)
 *
 * Given an integer array nums and an integer k, return the number of subarrays of nums where the greatest
 * common divisor of the subarray's elements is k.
 *
 * A subarray is a contiguous non-empty sequence of elements within an array.
 *
 * The greatest common divisor of an array is the largest integer that evenly divides all the array elements.
 *
 * Example 1:
 *
 * Input: nums = [9,3,1,2,6,3], k = 3
 * Output: 4
 * Explanation: The subarrays of nums where 3 is the greatest common divisor of all the subarray's elements are:
 * - [9,3,1,2,6,3]
 * - [9,3,1,2,6,3]
 * - [9,3,1,2,6,3]
 * - [9,3,1,2,6,3]
 *
 * Example 2:
 *
 * Input: nums = [4], k = 7
 * Output: 0
 * Explanation: There are no subarrays of nums where 7 is the greatest common divisor of all the subarray's
 * elements.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 1000
 *
 * - 1 <= nums[i], k <= 10^9
 */
public class Solution2447_NumberOfSubarraysWithGcdEqualToK_Approach2 {
    public static int gcd(int a, int b){
        // int min = Math.min(a, b);
        // for(int i=min; i>=2; i--){
        //     if(a%i==0 & b%i==0) return i;
        // }
        // return 1;
        if(a==0) return b;
        return gcd(b%a, a);
    }
    public int subarrayGCD(int[] nums, int k) {
        int count = 0;
        for(int i=0; i<nums.length; i++){
            int g = nums[i];
            for(int j=i; j<nums.length; j++){
                g = gcd(g, nums[j]);
                if(g == k) count++;
            }
        }
        return count;
    }
}
