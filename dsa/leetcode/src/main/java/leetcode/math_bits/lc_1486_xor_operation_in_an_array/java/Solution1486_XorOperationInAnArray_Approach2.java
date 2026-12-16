package leetcode.math_bits.lc_1486_xor_operation_in_an_array.java;

// Problem: XOR Operation in an Array
// Approach 2/2: Beats 100% with constant time O(1) and constant space O(1). JAVA
// Source: https://leetcode.com/problems/xor-operation-in-an-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1486 - XOR Operation in an Array (Easy)
 *
 * You are given an integer n and an integer start.
 *
 * Define an array nums where nums[i] = start + 2 * i (0-indexed) and n == nums.length.
 *
 * Return the bitwise XOR of all elements of nums.
 *
 * Example 1:
 *
 * Input: n = 5, start = 0
 * Output: 8
 * Explanation: Array nums is equal to [0, 2, 4, 6, 8] where (0 ^ 2 ^ 4 ^ 6 ^ 8) = 8.
 * Where "^" corresponds to bitwise XOR operator.
 *
 * Example 2:
 *
 * Input: n = 4, start = 3
 * Output: 8
 * Explanation: Array nums is equal to [3, 5, 7, 9] where (3 ^ 5 ^ 7 ^ 9) = 8.
 *
 * Constraints:
 *
 * - 1 <= n <= 1000
 *
 * - 0 <= start <= 1000
 *
 * - n == nums.length
 */
public class Solution1486_XorOperationInAnArray_Approach2 {
    public int xorOperation(int n, int start) {
        int result= 0;
        if(n==0 || n==1)
            return start;
        int end = start + 2*(n-1);
        int prevEnd = (start-2)<=0?0:(start-2);
        if(start%2==0){
            result = getEvenXor(end) ^ getEvenXor(prevEnd);
        
        }else{
            result = getOddXor(end) ^ getOddXor(prevEnd);
        }
        return result;
    }
    public int getEvenXor(int n){
        if(n==0)
            return 0;
        n=n/2;
        if (n % 4 == 0)
            return 2*n;
        if (n % 4 == 1)
            return 2;
        if (n % 4 == 2)
            return 2*(n + 1);
        return 0;
    
    }
    public int getOddXor(int n){
        int k =n;
        n = (n+1)/2; //Gets which odd number it is. (ith odd number=2*i-1, n=2*i+1 =>i=(n+1)/2)
        if(n%4==1)
            return k;
        if (n % 4 ==2)
            return 2;
        if (n % 4 == 3)
            return k+2;
        return 0;
    }
