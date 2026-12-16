package leetcode.trees.lc_3209_number_of_subarrays_with_and_value_of_k.java;

// Problem: Number of Subarrays With AND Value of K
// Approach 1/2: O(N) TC, O(1) SC | 45ms CRUSHES 100%(proof) | EXPLANATION | Simple Logic + EASY Bit Manipulation
// Source: https://leetcode.com/problems/number-of-subarrays-with-and-value-of-k/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3209 - Number of Subarrays With AND Value of K (Hard)
 *
 * Given an array of integers nums and an integer k, return the number of subarrays of nums where the
 * bitwise AND of the elements of the subarray equals k.
 *
 * Example 1:
 *
 * Input: nums = [1,1,1], k = 1
 *
 * Output: 6
 *
 * Explanation:
 *
 * All subarrays contain only 1's.
 *
 * Example 2:
 *
 * Input: nums = [1,1,2], k = 1
 *
 * Output: 3
 *
 * Explanation:
 *
 * Subarrays having an AND value of 1 are: [1,1,2], [1,1,2], [1,1,2].
 *
 * Example 3:
 *
 * Input: nums = [1,2,3], k = 2
 *
 * Output: 2
 *
 * Explanation:
 *
 * Subarrays having an AND value of 2 are: [1,2,3], [1,2,3].
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - 0 <= nums[i], k <= 10^9
 */
public class Solution3209_NumberOfSubarraysWithAndValueOfK_Approach1 {
    public long countSubarrays(int[] nums, int k) {
        //store latest index with jth bit turned off
        int[] zeroBits = new int[31];
        Arrays.fill(zeroBits, -1);

        int n = nums.length, prevInvalid = -1;
        long ans = 0;
        for(int i = 0; i < n; i++) {
            int num = nums[i];
            if((num & k) != k) { //if current index is invalid
                prevInvalid = i; //set prev invalid index to current index
                continue;
            }

            //track first index where all extra bits are cancelled
            int minZero = i;
            for(int j = 0; j < 31; j++) {
                if((num >>> j & 1) == 0) zeroBits[j] = i; //update zeroBits with current number
                else if((k >>> j & 1) == 0) minZero = Math.min(minZero, zeroBits[j]); //find the min zero index
            }

            //all subarrays ending at i and starting between 
            //the prev invalid index and the min zero index are valid
            if(minZero > prevInvalid) ans += minZero - prevInvalid;
        }
        return ans;
    }
}
