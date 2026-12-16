package leetcode.dp.lc_1955_count_number_of_special_subsequences.java;

// Problem: Count Number of Special Subsequences
// Approach 2/2: DP solution with detailed approach || Java
// Source: https://leetcode.com/problems/count-number-of-special-subsequences/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1955 - Count Number of Special Subsequences (Hard)
 *
 * A sequence is special if it consists of a positive number of 0s, followed by a positive number of 1s,
 * then a positive number of 2s.
 *
 * - For example, [0,1,2] and [0,0,1,1,1,2] are special.
 *
 * - In contrast, [2,1,0], [1], and [0,1,2,0] are not special.
 *
 * Given an array nums (consisting of only integers 0, 1, and 2), return the number of different
 * subsequences that are special. Since the answer may be very large, return it modulo 10^9 + 7.
 *
 * A subsequence of an array is a sequence that can be derived from the array by deleting some or no
 * elements without changing the order of the remaining elements. Two subsequences are different if the set
 * of indices chosen are different.
 *
 * Example 1:
 *
 * Input: nums = [0,1,2,2]
 * Output: 3
 * Explanation: The special subsequences are bolded [0,1,2,2], [0,1,2,2], and [0,1,2,2].
 *
 * Example 2:
 *
 * Input: nums = [2,2,0,0]
 * Output: 0
 * Explanation: There are no special subsequences in [2,2,0,0].
 *
 * Example 3:
 *
 * Input: nums = [0,1,2,0,1,2]
 * Output: 7
 * Explanation: The special subsequences are bolded:
 * - [0,1,2,0,1,2]
 * - [0,1,2,0,1,2]
 * - [0,1,2,0,1,2]
 * - [0,1,2,0,1,2]
 * - [0,1,2,0,1,2]
 * - [0,1,2,0,1,2]
 * - [0,1,2,0,1,2]
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - 0 <= nums[i] <= 2
 */
public class Solution1955_CountNumberOfSpecialSubsequences_Approach2 {
    public int countSpecialSubsequences(int[] nums) {
        int zero = 0, one = 0, two = 0;
        int mod = (int)1e9+7;

        for(int i = 0;i<nums.length;i++){
            if(nums[i] == 0){
                zero = ((2*zero)%mod)+1;
            }else if(nums[i] == 1){
                one = (((2*one)%mod)+zero)%mod;
            }else{
                two = (((2*two)%mod)+one)%mod;
            }
        }

        return (int)(two%mod);
    }
}
