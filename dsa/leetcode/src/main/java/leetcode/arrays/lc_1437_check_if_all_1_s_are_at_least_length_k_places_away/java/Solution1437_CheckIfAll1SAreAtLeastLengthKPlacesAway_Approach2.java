package leetcode.arrays.lc_1437_check_if_all_1_s_are_at_least_length_k_places_away.java;

// Problem: Check If All 1's Are at Least Length K Places Away
// Approach 2/3: Check i-last-1<k if s[i]==1||beats 100%
// Source: https://leetcode.com/problems/check-if-all-1s-are-at-least-length-k-places-away/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1437 - Check If All 1's Are at Least Length K Places Away (Easy)
 *
 * Given an binary array nums and an integer k, return true if all 1's are at least k places away from each
 * other, otherwise return false.
 *
 * Example 1:
 *
 * Input: nums = [1,0,0,0,1,0,0,1], k = 2
 * Output: true
 * Explanation: Each of the 1s are at least 2 places away from each other.
 *
 * Example 2:
 *
 * Input: nums = [1,0,0,1,0,1], k = 2
 * Output: false
 * Explanation: The second 1 and third 1 are only one apart from each other.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - 0 <= k <= nums.length
 *
 * - nums[i] is 0 or 1
 */
public class Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach2 {
    public boolean kLengthApart(int[] nums, int k) {
        final int n=nums.length;
        int last=-100000000;
        for(int i=0; i<n; i++){
            if (nums[i]==1){
                if (i-last-1<k) return false;
                last=i;
            }
        }
        return true;
        
    }
}
