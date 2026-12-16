package leetcode.dp.lc_2750_ways_to_split_array_into_good_subarrays.java;

// Problem: Ways to Split Array Into Good Subarrays
// Approach 1/1: Easiest Java Solution!!!
// Source: https://leetcode.com/problems/ways-to-split-array-into-good-subarrays/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2750 - Ways to Split Array Into Good Subarrays (Medium)
 *
 * You are given a binary array nums.
 *
 * A subarray of an array is good if it contains exactly one element with the value 1.
 *
 * Return an integer denoting the number of ways to split the array nums into good subarrays. As the number
 * may be too large, return it modulo 10^9 + 7.
 *
 * A subarray is a contiguous non-empty sequence of elements within an array.
 *
 * Example 1:
 *
 * Input: nums = [0,1,0,0,1]
 * Output: 3
 * Explanation: There are 3 ways to split nums into good subarrays:
 * - [0,1] [0,0,1]
 * - [0,1,0] [0,1]
 * - [0,1,0,0] [1]
 *
 * Example 2:
 *
 * Input: nums = [0,1,0]
 * Output: 1
 * Explanation: There is 1 way to split nums into good subarrays:
 * - [0,1,0]
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - 0 <= nums[i] <= 1
 */
public class Solution2750_WaysToSplitArrayIntoGoodSubarrays {
    int mod = 1000000007;
    public int numberOfGoodSubarraySplits(int[] nums) {
        int n = nums.length;
        int count=0;
        for(int i=0;i<n;i++)
            {
                if(nums[i]==1)count++;
            }
        if(count==1 || count==0)return count;
        int idx1=0,idx2=0;
        for(int i=0;i<n;i++)
            {
                if(nums[i]==1)
                {
                    idx1=i;
                    break;
                }
            }
        for(int i=n-1;i>=0;i--)
            {
                if(nums[i]==1)
                {
                    idx2=i;
                    break;
                }
            }
            long ans=1;
            int zeroes=0;
        for(int i=idx1+1;i<=idx2;i++)
        {
            if(nums[i]==0)zeroes++;
            else
            {
                ans = (ans*(zeroes+1))%mod;
                zeroes=0;
            }
        }
        return (int)ans;
    }
}
