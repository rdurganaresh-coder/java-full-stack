package leetcode.math_bits.lc_2447_number_of_subarrays_with_gcd_equal_to_k.java;

// Problem: Number of Subarrays With GCD Equal to K
// Approach 3/3: Number of Subarrays Where GCD Equals K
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
public class Solution2447_NumberOfSubarraysWithGcdEqualToK_Approach3 {
    private static int gcd(int a, int b){
        if(a==0){
            return b;
        }
        int temp = gcd(b%a, a);
    return temp;
    }
    public int subarrayGCD(int[] nums, int k) {
        int n = nums.length;
        int count = 0;
        for(int i=0; i<n; i++){
            int ans = 0;
            for(int j=i; j<n; j++){
                ans = gcd(ans, nums[j]);
                if(ans == k){
                    count++;
                }
                if(ans<k){
                    break;
                }
            }
        }
    return count;
    }
}
