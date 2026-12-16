package leetcode.arrays.lc_1437_check_if_all_1_s_are_at_least_length_k_places_away.java;

// Problem: Check If All 1's Are at Least Length K Places Away
// Approach 3/3: 🔥BEATS 💯%🎯 | Space: O(1) |✨SUPER EASY BEGINNERS👏| JAVA | JS | C | C++ | PYTHON | DART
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
public class Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach3 {
  bool kLengthApart(List<int> nums, int k) {
 int lastOccured = -1;
 for(int i= 0 ; i < nums.length; i++){
    if(nums[i] == 1){
        if(lastOccured == -1){
            lastOccured = i;
            continue;
        }
            int gap = i - lastOccured - 1;
            if( gap < k) return false;
            lastOccured = i;
    }
 } 

    return true;
      }
}
