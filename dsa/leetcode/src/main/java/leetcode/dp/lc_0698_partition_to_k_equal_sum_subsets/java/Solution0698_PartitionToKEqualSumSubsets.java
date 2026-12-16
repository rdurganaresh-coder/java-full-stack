package leetcode.dp.lc_0698_partition_to_k_equal_sum_subsets.java;

// Problem: Partition to K Equal Sum Subsets
// Approach 1/1: NeetCode Optimal Java
// Source: https://leetcode.com/problems/partition-to-k-equal-sum-subsets/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #698 - Partition to K Equal Sum Subsets (Medium)
 *
 * Given an integer array nums and an integer k, return true if it is possible to divide this array into k
 * non-empty subsets whose sums are all equal.
 *
 * Example 1:
 *
 * Input: nums = [4,3,2,3,5,2,1], k = 4
 * Output: true
 * Explanation: It is possible to divide it into 4 subsets (5), (1, 4), (2,3), (2,3) with equal sums.
 *
 * Example 2:
 *
 * Input: nums = [1,2,3,4], k = 3
 * Output: false
 *
 * Constraints:
 *
 * - 1 <= k <= nums.length <= 16
 *
 * - 1 <= nums[i] <= 10^4
 *
 * - The frequency of each element is in the range [1, 4].
 */
public class Solution0698_PartitionToKEqualSumSubsets {
    int target;
  
    public boolean canPartitionKSubsets(int[] nums, int k) {
        int sum = 0;
        for(int n : nums){
            sum += n;
        }
        if(sum%k != 0)
            return false;
        
        target = sum / k;
        boolean[] used = new boolean[nums.length];
        return backtrack(nums, 0, k, 0, used);
    }

    private boolean backtrack(int[] nums, int i, int k, int subsetSum, boolean[] used){
        if(k == 0)
            return true;
        if(subsetSum == target)
            return backtrack(nums, 0, k-1, 0, used);

        for(int j = i; j < nums.length; j++){
            if(j > 0 && !used[j-1] && nums[j] == nums[j-1])
                continue;
            if(used[j] || subsetSum + nums[j] > target)
                continue;
            
            used[j] = true;
            if(backtrack(nums, j+1, k, subsetSum + nums[j], used))
                return true;

            used[j] = false;        
        }
        return false;        
    }
}
