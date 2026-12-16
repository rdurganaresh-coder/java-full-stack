package leetcode.arrays.lc_1589_maximum_sum_obtained_of_any_permutation.java;

// Problem: Maximum Sum Obtained of Any Permutation
// Approach 1/3: Easy JAVA Solution || Written By Beginner Coder.
// Source: https://leetcode.com/problems/maximum-sum-obtained-of-any-permutation/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1589 - Maximum Sum Obtained of Any Permutation (Medium)
 *
 * We have an array of integers, nums, and an array of requests where requests[i] = [start_i, end_i]. The
 * i^th request asks for the sum of nums[start_i] + nums[start_i + 1] + ... + nums[end_i - 1] + nums[end_i].
 * Both start_i and end_i are 0-indexed.
 *
 * Return the maximum total sum of all requests among all permutations of nums.
 *
 * Since the answer may be too large, return it modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3,4,5], requests = [[1,3],[0,1]]
 * Output: 19
 * Explanation: One permutation of nums is [2,1,3,4,5] with the following result:
 * requests[0] -> nums[1] + nums[2] + nums[3] = 1 + 3 + 4 = 8
 * requests[1] -> nums[0] + nums[1] = 2 + 1 = 3
 * Total sum: 8 + 3 = 11.
 * A permutation with a higher total sum is [3,5,4,2,1] with the following result:
 * requests[0] -> nums[1] + nums[2] + nums[3] = 5 + 4 + 2 = 11
 * requests[1] -> nums[0] + nums[1] = 3 + 5  = 8
 * Total sum: 11 + 8 = 19, which is the best that you can do.
 *
 * Example 2:
 *
 * Input: nums = [1,2,3,4,5,6], requests = [[0,1]]
 * Output: 11
 * Explanation: A permutation with the max total sum is [6,5,4,3,2,1] with request sums [11].
 *
 * Example 3:
 *
 * Input: nums = [1,2,3,4,5,10], requests = [[0,2],[1,3],[1,1]]
 * Output: 47
 * Explanation: A permutation with the max total sum is [4,10,5,3,2,1] with request sums [19,18,10].
 *
 * Constraints:
 *
 * - n == nums.length
 *
 * - 1 <= n <= 10^5
 *
 * - 0 <= nums[i] <= 10^5
 *
 * - 1 <= requests.length <= 10^5
 *
 * - requests[i].length == 2
 *
 * - 0 <= start_i <= end_i < n
 */
public class Solution1589_MaximumSumObtainedOfAnyPermutation_Approach1 {
    int MOD = 1000000007;
    public int maxSumRangeQuery(int[] nums, int[][] requests) {
        int n = nums.length;
        int[] events = new int[n];
        for( int[] req : requests ) {
            int start = req[0];
            int end = req[1];
            
            events[start] += 1;
            if( end + 1 < n ) {                 // here we take the [start, end] to take the end part also we do the end + 1.
                events[end + 1] -= 1;           //we do end + 1 becuase we include the start and end both. 
            }
        }

        // cumulative sum;
        for( int i = 1; i < n; i++ ) {
            events[i] += events[i - 1];
        }

        long result = 0;
        Arrays.sort( events );    
        Arrays.sort( nums );      

        for( int i = n - 1; i >= 0 ; i-- ) {
            long res = (long) events[i] * nums[i];
            result = ( result + res ) % MOD;
        }
        return (int) result;
    }
}
