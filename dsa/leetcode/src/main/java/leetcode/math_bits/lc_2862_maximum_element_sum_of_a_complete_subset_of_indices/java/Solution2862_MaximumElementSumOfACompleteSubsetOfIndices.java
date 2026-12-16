package leetcode.math_bits.lc_2862_maximum_element_sum_of_a_complete_subset_of_indices.java;

// Problem: Maximum Element-Sum of a Complete Subset of Indices
// Approach 1/1: Shortest and simplest solution 
// Source: https://leetcode.com/problems/maximum-element-sum-of-a-complete-subset-of-indices/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2862 - Maximum Element-Sum of a Complete Subset of Indices (Hard)
 *
 * You are given a 1-indexed array nums. Your task is to select a complete subset from nums where every pair
 * of selected indices multiplied is a perfect square,. i. e. if you select a_i and a_j, i * j must be a
 * perfect square.
 *
 * Return the sum of the complete subset with the maximum sum.
 *
 * Example 1:
 *
 * Input: nums = [8,7,3,5,7,2,4,9]
 *
 * Output: 16
 *
 * Explanation:
 *
 * We select elements at indices 2 and 8 and 2 * 8 is a perfect square.
 *
 * Example 2:
 *
 * Input: nums = [8,10,3,8,1,13,7,9,4]
 *
 * Output: 20
 *
 * Explanation:
 *
 * We select elements at indices 1, 4, and 9. 1 * 4, 1 * 9, 4 * 9 are perfect squares.
 *
 * Constraints:
 *
 * - 1 <= n == nums.length <= 10^4
 *
 * - 1 <= nums[i] <= 10^9
 */
public class Solution2862_MaximumElementSumOfACompleteSubsetOfIndices {
    public long maximumSum(List<Integer> nums) {

        long ans = 0 ;
        for(int i = 1 ; i <= 1000 ; i++ ) {

            long tp = 0 ; 
            for(int j = 1 ; i*j*j <= nums.size()  ; j++ ) {
                tp += nums.get( i*j*j -1  ) ;
            }
            ans = Math.max( tp , ans ) ;

        }

        return ans ; 
        
    }
}
