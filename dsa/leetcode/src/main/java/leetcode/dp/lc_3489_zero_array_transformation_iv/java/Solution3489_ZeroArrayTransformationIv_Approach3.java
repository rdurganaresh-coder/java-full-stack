package leetcode.dp.lc_3489_zero_array_transformation_iv.java;

// Problem: Zero Array Transformation IV
// Approach 3/3: ✅Very Intuitive | Explained All possible ways | Easy Explanation | why not segTree & Diff+BS  💎
// Source: https://leetcode.com/problems/zero-array-transformation-iv/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3489 - Zero Array Transformation IV (Medium)
 *
 * You are given an integer array nums of length n and a 2D array queries, where queries[i] = [l_i, r_i, val_i].
 *
 * Each queries[i] represents the following action on nums:
 *
 * - Select a subset of indices in the range [l_i, r_i] from nums.
 *
 * - Decrement the value at each selected index by exactly val_i.
 *
 * A Zero Array is an array with all its elements equal to 0.
 *
 * Return the minimum possible non-negative value of k, such that after processing the first k queries in
 * sequence, nums becomes a Zero Array. If no such k exists, return -1.
 *
 * Example 1:
 *
 * Input: nums = [2,0,2], queries = [[0,2,1],[0,2,1],[1,1,3]]
 *
 * Output: 2
 *
 * Explanation:
 *
 * - For query 0 (l = 0, r = 2, val = 1):
 *
 * - Decrement the values at indices [0, 2] by 1.
 *
 * - The array will become [1, 0, 1].
 *
 * - For query 1 (l = 0, r = 2, val = 1):
 *
 * - Decrement the values at indices [0, 2] by 1.
 *
 * - The array will become [0, 0, 0], which is a Zero Array. Therefore, the minimum value of k is 2.
 *
 * Example 2:
 *
 * Input: nums = [4,3,2,1], queries = [[1,3,2],[0,2,1]]
 *
 * Output: -1
 *
 * Explanation:
 *
 * It is impossible to make nums a Zero Array even after all the queries.
 *
 * Example 3:
 *
 * Input: nums = [1,2,3,2,1], queries = [[0,1,1],[1,2,1],[2,3,2],[3,4,1],[4,4,1]]
 *
 * Output: 4
 *
 * Explanation:
 *
 * - For query 0 (l = 0, r = 1, val = 1):
 *
 * - Decrement the values at indices [0, 1] by 1.
 *
 * - The array will become [0, 1, 3, 2, 1].
 *
 * - For query 1 (l = 1, r = 2, val = 1):
 *
 * - Decrement the values at indices [1, 2] by 1.
 *
 * - The array will become [0, 0, 2, 2, 1].
 *
 * - For query 2 (l = 2, r = 3, val = 2):
 *
 * - Decrement the values at indices [2, 3] by 2.
 *
 * - The array will become [0, 0, 0, 0, 1].
 *
 * - For query 3 (l = 3, r = 4, val = 1):
 *
 * - Decrement the value at index 4 by 1.
 *
 * - The array will become [0, 0, 0, 0, 0]. Therefore, the minimum value of k is 4.
 *
 * Example 4:
 *
 * Input: nums = [1,2,3,2,6], queries = [[0,1,1],[0,2,1],[1,4,2],[4,4,4],[3,4,1],[4,4,5]]
 *
 * Output: 4
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10
 *
 * - 0 <= nums[i] <= 1000
 *
 * - 1 <= queries.length <= 1000
 *
 * - queries[i] = [l_i, r_i, val_i]
 *
 * - 0 <= l_i <= r_i < nums.length
 *
 * - 1 <= val_i <= 10
 */
public class Solution3489_ZeroArrayTransformationIv_Approach3{
    public int minZeroArray(int[] nums, int[][] queries) {
        if(Arrays.stream(nums).allMatch(x -> x == 0)) return 0 ; 
        int n = nums.length ; 
        int q = queries.length ;
        int l = 0 ; 
        int r = q-1 ; 
        int interRes = -1 ;
        while(l <= r){
            int mid = l + (r-l)/2 ; 
            if(isPossible(nums , queries , mid)){
                interRes = mid+1 ; 
                r = mid - 1; 
            }else{
                l = mid + 1; 
            }
        }
        return interRes ;
    }
    public boolean isPossible(int[] nums ,int[][] queries , int k){
        for(int j = 0 ; j < nums.length ; j++){
            if(nums[j] == 0) continue ; 
            List<Integer> arr = new ArrayList<>();
            for(int i = 0 ; i <= k ; i++){
                int L = queries[i][0];
                int R = queries[i][1];
                int val = queries[i][2];
                if(j >= L && j <= R){
                    arr.add(val);
                }
            }
            if(!targetSum(arr , nums[j])){
                return false ;
            }
        }
        return true ;
    }
    public boolean targetSum(List<Integer> nums , int target){
        //We'll use tabulation for target SUm 
        int n = nums.size();
        boolean[][] dp = new boolean[n+1][target+1];
        for(int i = 0 ; i <= n ; i++){
            dp[i][0] = true ;//bae case as sum of 0 is always possible
        }
        for(int i = 1 ; i <= n ; i++){
            for(int j = 0 ; j <= target ; j++){
                if(j < nums.get(i-1)){
                    dp[i][j] = dp[i-1][j];
                }else{
                    dp[i][j] = dp[i-1][j] || dp[i-1][j-nums.get(i-1)];
                }
            }
        }
        return dp[n][target];
    }
}
