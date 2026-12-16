package leetcode.math_bits.lc_2527_find_xor_beauty_of_array.java;

// Problem: Find Xor-Beauty of Array
// Approach 2/2: Amazing solution to the problem
// Source: https://leetcode.com/problems/find-xor-beauty-of-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2527 - Find Xor-Beauty of Array (Medium)
 *
 * You are given a 0-indexed integer array nums.
 *
 * The effective value of three indices i, j, and k is defined as ((nums[i] | nums[j]) & nums[k]).
 *
 * The xor-beauty of the array is the XORing of the effective values of all the possible triplets of indices
 * (i, j, k) where 0 <= i, j, k < n.
 *
 * Return the xor-beauty of nums.
 *
 * Note that:
 *
 * - val1 | val2 is bitwise OR of val1 and val2.
 *
 * - val1 & val2 is bitwise AND of val1 and val2.
 *
 * Example 1:
 *
 * Input: nums = [1,4]
 * Output: 5
 * Explanation:
 * The triplets and their corresponding effective values are listed below:
 * - (0,0,0) with effective value ((1 | 1) & 1) = 1
 * - (0,0,1) with effective value ((1 | 1) & 4) = 0
 * - (0,1,0) with effective value ((1 | 4) & 1) = 1
 * - (0,1,1) with effective value ((1 | 4) & 4) = 4
 * - (1,0,0) with effective value ((4 | 1) & 1) = 1
 * - (1,0,1) with effective value ((4 | 1) & 4) = 4
 * - (1,1,0) with effective value ((4 | 4) & 1) = 0
 * - (1,1,1) with effective value ((4 | 4) & 4) = 4
 * Xor-beauty of array will be bitwise XOR of all beauties = 1 ^ 0 ^ 1 ^ 4 ^ 1 ^ 4 ^ 0 ^ 4 = 5.
 *
 * Example 2:
 *
 * Input: nums = [15,45,20,2,34,35,5,44,32,30]
 * Output: 34
 * Explanation: The xor-beauty of the given array is 34.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - 1 <= nums[i] <= 10^9
 */
public class Solution2527_FindXorBeautyOfArray_Approach2 {
    public int xorBeauty(int[] nums) {
        // int n = nums.length;
        // int len = pow(n,3);
        // int[] XorBeauty = new int[len];
        // int i = 0;
        // int j = 0;
        // int k = 0;
        // int index = 0;
        
        // while(i < nums.length) {
        //     j = 0;
        //     while(j < nums.length) {
        //         k = 0;
        //         while(k < nums.length) {
        //             XorBeauty[index] = (nums[i] | nums[j]) & nums[k];
        //             index++;
        //             k++;
        //         }
        //         j++;
        //     }
        //     i++;
        // }
        
        // int result = XorBeauty[0];
        // for(int x = 1; x < index; x++) {
        //     result ^= XorBeauty[x];
        // }
        
        // return result;
        
        // when obserbed carefully as well as applying a bit of logic rather thinking 
        // brute force idea the result comes out be the the xor of the array elements 
        // itself. eg [1,4]1&4 will always be 0,the unequal bits anyways to become zero .
        // there fore the final numberscome to be the array elements xor itself.

        int result=0;
        for(int num :nums){
            result^=num;
        }
        return result;
        
    }
    
    private int pow(int x,int n) {
        if (n == 0) return 1;
        
        long N = n; 
        if (N < 0) {
            x = 1 / x;
            N = -N;
        }
        
        double result = 1;
        while (N > 0) {
            if ((N & 1) == 1) { 
                result *= x;
            }
            x *= x; 
            N >>= 1; 
        }
        return (int)result;
    }
}
