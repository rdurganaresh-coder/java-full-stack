package leetcode.two_pointers.lc_0219_contains_duplicate_ii.java;

// Problem: Contains Duplicate II
// Approach 2/3: 【Video】2 solutions - HashMap & Set
// Source: https://leetcode.com/problems/contains-duplicate-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #219 - Contains Duplicate II (Easy)
 *
 * Given an integer array nums and an integer k, return true if there are two distinct indices i and j in
 * the array such that nums[i] == nums[j] and abs(i - j) <= k.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3,1], k = 3
 * Output: true
 *
 * Example 2:
 *
 * Input: nums = [1,0,1,1], k = 1
 * Output: true
 *
 * Example 3:
 *
 * Input: nums = [1,2,3,1,2,3], k = 2
 * Output: false
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - -10^9 <= nums[i] <= 10^9
 *
 * - 0 <= k <= 10^5
 */
public class Solution0219_ContainsDuplicateIi_Approach2 {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Map<Integer, Integer> seen = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int val = nums[i];
            if (seen.containsKey(val) && i - seen.get(val) <= k) {
                return true;
            }
            seen.put(val, i);
        }

        return false;        
    }
}
