package leetcode.dp.lc_3444_minimum_increments_for_target_multiples_in_an_array.java;

// Problem: Minimum Increments for Target Multiples in an Array
// Approach 3/3: Java DP
// Source: https://leetcode.com/problems/minimum-increments-for-target-multiples-in-an-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3444 - Minimum Increments for Target Multiples in an Array (Hard)
 *
 * You are given two arrays, nums and target.
 *
 * In a single operation, you may increment any element of nums by 1.
 *
 * Return the minimum number of operations required so that each element in target has at least one multiple
 * in nums.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3], target = [4]
 *
 * Output: 1
 *
 * Explanation:
 *
 * The minimum number of operations required to satisfy the condition is 1.
 *
 * - Increment 3 to 4 with just one operation, making 4 a multiple of itself.
 *
 * Example 2:
 *
 * Input: nums = [8,4], target = [10,5]
 *
 * Output: 2
 *
 * Explanation:
 *
 * The minimum number of operations required to satisfy the condition is 2.
 *
 * - Increment 8 to 10 with 2 operations, making 10 a multiple of both 5 and 10.
 *
 * Example 3:
 *
 * Input: nums = [7,9,10], target = [7]
 *
 * Output: 0
 *
 * Explanation:
 *
 * Target 7 already has a multiple in nums, so no additional operations are needed.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 5 * 10^4
 *
 * - 1 <= target.length <= 4
 *
 * - target.length <= nums.length
 *
 * - 1 <= nums[i], target[i] <= 10^4
 */
public class Solution3444_MinimumIncrementsForTargetMultiplesInAnArray_Approach3 {
    public int minimumIncrements(int[] nums, int[] target) {
        int n = nums.length;
        int len = 1 << target.length;
        long[][] result = new long[n][len]; //will be the dp values. Using long is avoid overflow, then final result won't exceed, but the middle calculation may cause problem if only int.
        long[] lcm = new long[len]; //Save the combination of the lcm
        for (int i = 0; i < target.length; i++)
        	 lcm[1 << i] = target[i];
        for (int i = 1; i < len; i++) {
        	if (lcm[i] > 0) {
        		result[0][i] = need(nums[0], lcm[i]);
        		continue;
        	}
        	lcm[i] = 1;
        	int index = 1;
        	while (index < i) {
        		if ((index & i) != 0)
        			lcm[i] = lcm(lcm[i], lcm[index]);
        		index = index << 1;
        	}
        	result[0][i] = need(nums[0], lcm[i]);
        } // calc lcm and the dp[0] values, the cost for nums[0] to fit each lcm combination.

        for (int j = 1; j < n; j++) {
            long[] now = new long[len];
            for (int i = 1; i < len; i++) 
            	now[i] = need(nums[j], lcm[i]);
            for (int i = 1; i < len; i++) {
            	result[j][i] = Math.min(result[j - 1][i], now[i]);
            	for (int k = 1; k < len; k++) {
            		if ((i | k) != i)
            			continue; // ignore the ones no need, like when we calc 101, only need 001 and 100, we don't need any x1x costs
            		result[j][i] = Math.min(result[j][i], now[k] + result[j - 1][i ^ k]);
            	}
            }
        }
       return (int)result[n - 1][len - 1];
    }
	
	private static long need(long num, long target) {
		long mod = num % target;
		if (mod == 0)
			return 0;
		else
			return target - mod;
    }
	
	private static long gcd(long a, long b) {
		if (a == 0)
          return b;
        if (b == 0)
          return a;
      
        if (a == b)
            return a;
      
        if (a > b)
            return gcd(a % b, b);
        return gcd(a, b % a);
	}
	
	private static long lcm(long a, long b) {
		long gcd = gcd(a, b);
		return (a / gcd) * b;
	}
}
