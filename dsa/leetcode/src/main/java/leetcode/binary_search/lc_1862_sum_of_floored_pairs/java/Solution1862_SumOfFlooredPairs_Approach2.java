package leetcode.binary_search.lc_1862_sum_of_floored_pairs.java;

// Problem: Sum of Floored Pairs
// Approach 2/3: Simple Java Solution || Prefix Sum
// Source: https://leetcode.com/problems/sum-of-floored-pairs/

import java.util.*;

import java.util.Arrays;

/**
 * [PROBLEM STATEMENT]
 * #1862 - Sum of Floored Pairs (Hard)
 *
 * Given an integer array nums, return the sum of floor(nums[i] / nums[j]) for all pairs of indices 0 <= i,
 * j < nums.length in the array. Since the answer may be too large, return it modulo 10^9 + 7.
 *
 * The floor() function returns the integer part of the division.
 *
 * Example 1:
 *
 * Input: nums = [2,5,9]
 * Output: 10
 * Explanation:
 * floor(2 / 5) = floor(2 / 9) = floor(5 / 9) = 0
 * floor(2 / 2) = floor(5 / 5) = floor(9 / 9) = 1
 * floor(5 / 2) = 2
 * floor(9 / 2) = 4
 * floor(9 / 5) = 1
 * We calculate the floor of the division for every pair of indices in the array then sum them up.
 *
 * Example 2:
 *
 * Input: nums = [7,7,7,7,7,7,7]
 * Output: 49
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - 1 <= nums[i] <= 10^5
 */
public class Solution1862_SumOfFlooredPairs_Approach2 {
    public int sumOfFlooredPairs(int[] arr) {
        
    	int i,j,k,max,n=arr.length;
    	long sum=0,tot=0;
    	Arrays.sort(arr);
    	max=arr[n-1];
    	int count[]=new int[max+1];
    	for(i=0;i<n;i++)
    		count[arr[i]]++;
    	for(i=1;i<=max;i++)
    		count[i]+=count[i-1];
    	for(k=0;k<n;k++)
    	{
            if(k>0&&arr[k]-arr[k-1]==0)
                continue;
            i=arr[k];
    		for(j=2;j<=max/i+1;j++)
    		{
    			int lower=i*(j-1)-1;
    			int upper=i*(j)-1;
    			sum+=(count[Math.min(max, upper)]-count[lower])*(j-1);
    		}
    		tot+=sum*(count[i]-count[i-1]);
            sum=0;
    	}
        return (int)(tot%1000000007);
    }
}
